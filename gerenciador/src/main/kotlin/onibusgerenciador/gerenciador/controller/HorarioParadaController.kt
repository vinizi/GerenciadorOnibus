package onibusgerenciador.gerenciador.controller
import onibusgerenciador.gerenciador.model.HorarioParada
import onibusgerenciador.gerenciador.service.HorarioParadaService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/horarios")
class HorarioParadaController(private val horarioParadaService: HorarioParadaService) {

    @GetMapping
    fun listarTodos(): List<HorarioParada> = horarioParadaService.listarTodos()

    @GetMapping("/{id}")
    fun buscarPorId(@PathVariable id: Long): ResponseEntity<HorarioParada> {
        val horario = horarioParadaService.buscarPorId(id)
        return if (horario != null) ResponseEntity.ok(horario)
        else ResponseEntity.notFound().build()
    }

    @PostMapping
    fun criar(@RequestBody horarioParada: HorarioParada): HorarioParada =
        horarioParadaService.criar(horarioParada)

    @PutMapping("/{id}")
    fun atualizar(
        @PathVariable id: Long,
        @RequestBody novo: HorarioParada
    ): ResponseEntity<HorarioParada> {
        val existente = horarioParadaService.buscarPorId(id)
        return if (existente != null) {
            val atualizado = existente.copy(
                horario = novo.horario,
                onibus = novo.onibus,
                parada = novo.parada
            )
            ResponseEntity.ok(horarioParadaService.criar(atualizado))
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @DeleteMapping("/{id}")
    fun deletar(@PathVariable id: Long): ResponseEntity<Void> {
        val existente = horarioParadaService.buscarPorId(id)
        return if (existente != null) {
            horarioParadaService.deletar(id)
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}
