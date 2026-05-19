//package jaycesar.mockgenerator.adapters.outbound
//
//import jaycesar.mockgenerator.domain.model.PedidoCartao
//import jaycesar.mockgenerator.domain.ports.outbound.PedidoPublisherPort
//import jaycesar.mockgenerator.domain.util.JsonUtil
//
//class FakePedidoPublisherAdapter : PedidoPublisherPort {
//    override fun publish(pedido: PedidoCartao) {
//        println("=== FakePedidoPublisher (local) ===")
//        println(JsonUtil.toJson(pedido))
//    }
//}