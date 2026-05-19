package jaycesar.mockgenerator.adapters.outbound

import jaycesar.mockgenerator.domain.model.PedidoCartao
import net.datafaker.Faker
import java.util.Locale
import kotlin.random.Random

class FakePedidoGeneratorAdapter : PedidoGeneratorPort{

    private val faker = Faker(Locale("pt-BR"))
    private val transportadoras = listOf("Loggi Express", "Total Express", "Correios Sedex", "Sequoia Log", "Flash Courier")
    private val bandeiras = listOf("Visa Platinum", "Mastercard Black", "Elo Nanquim")
    private val regioes = listOf("Zona Sul", "Zona Norte", "Zona Leste", "Zona Oeste", "Centro", "Grande SP")
    private val motivosFalha = listOf(
        "Endereço não localizado (Número inexistente)",
        "Destinatário ausente nas 3 tentativas",
        "Área com restrição de entrega (Risco de segurança)",
        "Mudou-se / Desconhecido no local",
        "Extravio de carga pela transportadora",
        "Recusado pelo destinatário"
    )

    override fun gerarPedido(): PedidoCartao {
        val status = if (Random.nextDouble() > 0.35) "SUCESSO" else "FALHA"
        val tentativas = if (status == "SUCESSO") Random.nextInt(1, 3) else 3
        val motivo = if (status == "FALHA") motivosFalha.random() else null

        return PedidoCartao(
            idPedido = faker.internet().uuid(),
            idCartao = "4532-xxxx-xxxx-" + faker.number().digits(4),
            bandeira = bandeiras.random(),
            valorLimite = Random.nextInt(1500, 25000).toDouble(),
            nome = faker.name().fullName(),
            cpf = gerarCpfValido(),
            numeroWhatsapp = "+55119" + faker.number().digits(8),
            numeroFixo = "+55113" + faker.number().digits(7),
            numeroContatoAlternativo = "+55119" + faker.number().digits(8),
            enderecoPrincipal = "${faker.address().streetName()}, ${faker.number().digit()} - ${faker.address().cityName()}",
            enderecoSecundario = if (Random.nextBoolean()) "Apto ${Random.nextInt(1, 120)} Bloco ${listOf("A", "B", "C").random()}" else "Casa",
            regiao = regioes.random(),
            transportadoraEnvolvida = transportadoras.random(),
            codigoRastreio = "BR" + faker.number().digits(9) + "XP",
            tentativasEntrega = tentativas,
            statusEntrega = status,
            motivoFalha = motivo
        )
    }

    private fun gerarCpfValido(): String {
        val num = List(9) { Random.nextInt(0, 9) }
        val d1 = num.vCpf(10)
        val d2 = (num + d1).vCpf(11)
        return (num + d1 + d2).joinToString("")
    }

    private fun List<Int>.vCpf(peso: Int): Int {
        val soma = this.zip(peso downTo 2).sumOf { it.first * it.second }
        val resto = soma % 11
        return if (resto < 2) 0 else 11 - resto
    }

}
