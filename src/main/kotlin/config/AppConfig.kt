package jaycesar.mockgenerator.config

import jaycesar.mockgenerator.adapters.outbound.FakePedidoGeneratorAdapter
import jaycesar.mockgenerator.adapters.outbound.PedidoGeneratorPort
import jaycesar.mockgenerator.adapters.outbound.SqsPedidoPublisherAdapter
import jaycesar.mockgenerator.application.usecase.GerarPedidoUseCase
import jaycesar.mockgenerator.domain.ports.outbound.PedidoPublisherPort
import jaycesar.mockgenerator.domain.service.PedidoGeneratorService
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.scheduling.annotation.EnableScheduling
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider
import software.amazon.awssdk.regions.Region
import software.amazon.awssdk.services.sqs.SqsClient
import java.net.URI

@Configuration
@EnableScheduling
class AppConfig {

    @Bean
    fun sqsClient(
        @Value("\${aws.region:us-east-1}") awsRegion: String,
        @Value("\${aws.sqs.endpoint:}") endpoint: String // opcional para LocalStack
    ): SqsClient {
        val builder = SqsClient.builder()
            .region(Region.of(awsRegion))
            .credentialsProvider(DefaultCredentialsProvider.create())

        if (endpoint.isNotBlank()) {
            builder.endpointOverride(URI.create(endpoint))
        }
        return builder.build()
    }

    /**
     * Único bean pedidoPublisherPort: injetamos o sqsClient e, se não houver queueUrl,
     * usamos o FakePublisher para desenvolvimento local.
     */
    @Bean
    fun pedidoPublisherPort(
        @Value("\${aws.sqs.queue-url:}") queueUrl: String,
        sqsClient: SqsClient
    ): PedidoPublisherPort {
        if (queueUrl.isBlank()) {
            throw IllegalStateException("Propriedade 'aws.sqs.queue-url' não definida. Defina em application.properties ou variáveis de ambiente para usar SQS real.")
        }
        return SqsPedidoPublisherAdapter(queueUrl, sqsClient)
    }

    @Bean
    fun pedidoGeneratorPort(): PedidoGeneratorPort {
        return FakePedidoGeneratorAdapter()
    }

    @Bean
    fun pedidoGeneratorService(
        pedidoGeneratorPort: PedidoGeneratorPort
    ): PedidoGeneratorService {
        return PedidoGeneratorService(
            pedidoGeneratorPort
        )
    }

    @Bean
    fun gerarPedidoUseCase(
        pedidoGeneratorService: PedidoGeneratorService,
        pedidoPublisherPort: PedidoPublisherPort
    ): GerarPedidoUseCase {
        return GerarPedidoUseCase(
            pedidoGeneratorService,
            pedidoPublisherPort
        )
    }
}