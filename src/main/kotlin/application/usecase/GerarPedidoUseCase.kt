package jaycesar.mockgenerator.application.usecase

import jaycesar.mockgenerator.domain.ports.outbound.PedidoPublisherPort
import jaycesar.mockgenerator.domain.service.PedidoGeneratorService

class GerarPedidoUseCase(
    private val pedidoGenerator: PedidoGeneratorService,
    private val pedidoPublisher: PedidoPublisherPort
) {
    fun execute() {
        val pedido = pedidoGenerator.gerarPedido()
        pedidoPublisher.publish(pedido)
        println(pedido)
    }
}
