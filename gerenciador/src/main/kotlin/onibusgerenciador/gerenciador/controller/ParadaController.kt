package onibusgerenciador.gerenciador.controller
import onibusgerenciador.gerenciador.model.Parada
import onibusgerenciador.gerenciador.service.ParadaService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/paradas")
class ParadaController(private val paradaService: ParadaService) {

    @GetMapping
    fun listarTodas(): List<Parada> = paradaService.listarTodas()

    @GetMapping("/{id}")
    fun buscarPorId(@PathVariable id: Long): ResponseEntity<Parada> {
        val parada = paradaService.buscarPorId(id)
        return if (parada != null) ResponseEntity.ok(parada)
        else ResponseEntity.notFound().build()
    }

    @PostMapping
    fun criar(@RequestBody parada: Parada): Parada = paradaService.criar(parada)

    @PutMapping("/{id}")
    fun atualizar(@PathVariable id: Long, @RequestBody novaParada: Parada): ResponseEntity<Parada> {
        val existente = paradaService.buscarPorId(id)
        return if (existente != null) {
            val atualizada = existente.copy(
                nome = novaParada.nome,
                rua = novaParada.rua,
                latitude = novaParada.latitude,
                longitude = novaParada.longitude
            )
            ResponseEntity.ok(paradaService.criar(atualizada))
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @DeleteMapping("/{id}")
    fun deletar(@PathVariable id: Long): ResponseEntity<Void> {
        val existente = paradaService.buscarPorId(id)
        return if (existente != null) {
            paradaService.deletar(id)
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}
