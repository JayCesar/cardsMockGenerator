package jaycesar.mockgenerator.adapters.outbound

import jaycesar.mockgenerator.domain.model.PedidoCartao
import jaycesar.mockgenerator.domain.ports.outbound.PedidoPublisherPort
import jaycesar.mockgenerator.domain.util.JsonUtil
import software.amazon.awssdk.services.sqs.SqsClient
import software.amazon.awssdk.services.sqs.model.SendMessageRequest

class SqsPedidoPublisherAdapter(
    private val queueUrl: String,
    private val sqsClient: SqsClient
) : PedidoPublisherPort {

    override fun publish(pedido: PedidoCartao) {
        val json = JsonUtil.toJson(pedido)
        val request = SendMessageRequest.builder()
            .queueUrl(queueUrl)
            .messageBody(json)
            .build()
        sqsClient.sendMessage(request)
        println("Mensagem enviada para SQS:")
        println(json)
    }
}





