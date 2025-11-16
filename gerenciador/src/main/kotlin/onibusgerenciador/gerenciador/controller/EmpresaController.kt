package onibusgerenciador.gerenciador.controller
import onibusgerenciador.gerenciador.model.Empresa
import onibusgerenciador.gerenciador.service.EmpresaService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/empresas")
class EmpresaController(private val empresaService: EmpresaService) {

    @GetMapping
    fun listarTodas(): List<Empresa> = empresaService.listarTodas()

    @GetMapping("/{id}")
    fun buscarPorId(@PathVariable id: Long): ResponseEntity<Empresa> {
        val empresa = empresaService.buscarPorId(id)
        return if (empresa != null) ResponseEntity.ok(empresa)
        else ResponseEntity.notFound().build()
    }

    @PostMapping
    fun criar(@RequestBody empresa: Empresa): Empresa =
        empresaService.criar(empresa)

    @DeleteMapping("/{id}")
    fun deletar(@PathVariable id: Long): ResponseEntity<Void> {
        val existente = empresaService.buscarPorId(id)
        return if (existente != null) {
            empresaService.deletar(id)
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}
