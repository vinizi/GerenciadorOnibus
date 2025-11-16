package onibusgerenciador.gerenciador.controller
import onibusgerenciador.gerenciador.model.Motorista
import onibusgerenciador.gerenciador.service.MotoristaService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/motoristas")
class MotoristaController(private val motoristaService: MotoristaService) {

    @GetMapping
    fun listarTodos(): List<Motorista> = motoristaService.listarTodos()

    @GetMapping("/{id}")
    fun buscarPorId(@PathVariable id: Long): ResponseEntity<Motorista> {
        val motorista = motoristaService.buscarPorId(id)
        return if (motorista != null) ResponseEntity.ok(motorista)
        else ResponseEntity.notFound().build()
    }

    @PostMapping
    fun criar(@RequestBody motorista: Motorista): Motorista =
        motoristaService.criar(motorista)

    @DeleteMapping("/{id}")
    fun deletar(@PathVariable id: Long): ResponseEntity<Void> {
        val existente = motoristaService.buscarPorId(id)
        return if (existente != null) {
            motoristaService.deletar(id)
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}
