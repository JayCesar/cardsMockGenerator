package jaycesar.mockgenerator.domain.service

import jaycesar.mockgenerator.adapters.outbound.PedidoGeneratorPort
import jaycesar.mockgenerator.domain.model.PedidoCartao

class PedidoGeneratorService(
    private val pedidoGeneratorPort: PedidoGeneratorPort
) {

    fun gerarPedido(): PedidoCartao {
        return pedidoGeneratorPort.gerarPedido()
    }
}