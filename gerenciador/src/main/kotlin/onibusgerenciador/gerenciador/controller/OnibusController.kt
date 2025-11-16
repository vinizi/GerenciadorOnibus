package onibusgerenciador.gerenciador.controller
import onibusgerenciador.gerenciador.model.Onibus
import onibusgerenciador.gerenciador.service.OnibusService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/onibus")
class OnibusController(private val onibusService: OnibusService) {

    @GetMapping
    fun listarTodos(): List<Onibus> = onibusService.listarTodos()

    @GetMapping("/{id}")
    fun buscarPorId(@PathVariable id: Long): ResponseEntity<Onibus> {
        val onibus = onibusService.buscarPorId(id)
        return if (onibus != null) ResponseEntity.ok(onibus)
        else ResponseEntity.notFound().build()
    }

    @PostMapping
    fun criar(@RequestBody onibus: Onibus): Onibus = onibusService.criar(onibus)

    @PutMapping("/{id}")
    fun atualizar(@PathVariable id: Long, @RequestBody novoOnibus: Onibus): ResponseEntity<Onibus> {
        val existente = onibusService.buscarPorId(id)
        return if (existente != null) {
            val atualizado = existente.copy(
                placa = novoOnibus.placa,
                capacidade = novoOnibus.capacidade,
                cor = novoOnibus.cor
            )
            ResponseEntity.ok(onibusService.criar(atualizado))
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @DeleteMapping("/{id}")
    fun deletar(@PathVariable id: Long): ResponseEntity<Void> {
        val existente = onibusService.buscarPorId(id)
        return if (existente != null) {
            onibusService.deletar(id)
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}
