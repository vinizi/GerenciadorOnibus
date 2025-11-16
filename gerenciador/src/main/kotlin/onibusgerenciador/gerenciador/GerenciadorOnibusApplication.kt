package onibusgerenciador.gerenciador

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class GerenciadorOnibusApplication

fun main(args: Array<String>) {
	runApplication<GerenciadorOnibusApplication>(*args)
}
