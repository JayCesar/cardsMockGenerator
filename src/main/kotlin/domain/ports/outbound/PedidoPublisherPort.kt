package jaycesar.mockgenerator.domain.ports.outbound

import jaycesar.mockgenerator.domain.model.PedidoCartao

interface PedidoPublisherPort {
    fun publish(pedido: PedidoCartao)
}
