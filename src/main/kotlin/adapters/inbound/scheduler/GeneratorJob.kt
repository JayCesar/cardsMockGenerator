package jaycesar.mockgenerator.adapters.inbound.scheduler

import jaycesar.mockgenerator.application.usecase.GerarPedidoUseCase
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Component

@Component
class GeneratorJob(private val gerarPedidoUseCase: GerarPedidoUseCase) {

    @Scheduled(fixedRate = 2000)
    fun executeTask() {
        try {
            gerarPedidoUseCase.execute()
            println("Pedido enviado")
        } catch (e: Exception) {
            println("Erro ao gerar pedido: ${e.message}")
            e.printStackTrace()
        }
    }
}
