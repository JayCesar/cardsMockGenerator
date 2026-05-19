package jaycesar.mockgenerator

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.scheduling.annotation.EnableScheduling

@SpringBootApplication
@EnableScheduling
class CardsMockGeneratorMain

fun main(args: Array<String>) {
    runApplication<CardsMockGeneratorMain>(*args)
}