package onibusgerenciador.gerenciador.controller

import onibusgerenciador.gerenciador.model.Passageiro
import onibusgerenciador.gerenciador.service.PassageiroService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/passageiros")
class PassageiroController(private val passageiroService: PassageiroService) {

    @GetMapping
    fun listarTodos(): List<Passageiro> = passageiroService.listarTodos()

    @GetMapping("/{id}")
    fun buscarPorId(@PathVariable id: Long): ResponseEntity<Passageiro> {
        val passageiro = passageiroService.buscarPorId(id)
        return if (passageiro != null) ResponseEntity.ok(passageiro)
        else ResponseEntity.notFound().build()
    }

    @PostMapping
    fun criar(@RequestBody passageiro: Passageiro): Passageiro =
        passageiroService.criar(passageiro)

    @DeleteMapping("/{id}")
    fun deletar(@PathVariable id: Long): ResponseEntity<Void> {
        val existente = passageiroService.buscarPorId(id)
        return if (existente != null) {
            passageiroService.deletar(id)
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}
