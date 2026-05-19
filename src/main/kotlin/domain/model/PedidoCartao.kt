package jaycesar.mockgenerator.domain.model

import java.time.Instant

data class PedidoCartao(
    val idPedido: String,
    val idCartao: String,
    val bandeira: String,
    val valorLimite: Double,
    val nome: String,
    val cpf: String,
    val numeroWhatsapp: String,
    val numeroFixo: String,
    val numeroContatoAlternativo: String,
    val enderecoPrincipal: String,
    val enderecoSecundario: String,
    val regiao: String,
    val transportadoraEnvolvida: String,
    val codigoRastreio: String,
    val tentativasEntrega: Int,
    val statusEntrega: String,
    val motivoFalha: String?,
    val timestamp: String = Instant.now().toString()
)
