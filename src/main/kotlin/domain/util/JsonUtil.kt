package jaycesar.mockgenerator.domain.util

import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import jaycesar.mockgenerator.domain.model.PedidoCartao

object JsonUtil {
    private val mapper = jacksonObjectMapper().apply {
        setSerializationInclusion(JsonInclude.Include.NON_NULL)
    }

    fun toJson(pedido: PedidoCartao): String {
        return mapper.writerWithDefaultPrettyPrinter().writeValueAsString(pedido)
    }
}
