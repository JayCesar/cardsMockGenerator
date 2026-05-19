package jaycesar.mockgenerator.adapters.outbound

import jaycesar.mockgenerator.domain.model.PedidoCartao

interface PedidoGeneratorPort {
    fun gerarPedido(): PedidoCartao
}