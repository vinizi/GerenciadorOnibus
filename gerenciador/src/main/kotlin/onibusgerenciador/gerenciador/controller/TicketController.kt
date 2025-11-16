package onibusgerenciador.gerenciador.controller
import onibusgerenciador.gerenciador.model.Ticket
import onibusgerenciador.gerenciador.service.TicketService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/tickets")
class TicketController(private val ticketService: TicketService) {

    @GetMapping
    fun listarTodos(): List<Ticket> = ticketService.listarTodos()

    @GetMapping("/{id}")
    fun buscarPorId(@PathVariable id: Long): ResponseEntity<Ticket> {
        val ticket = ticketService.buscarPorId(id)
        return if (ticket != null) ResponseEntity.ok(ticket)
        else ResponseEntity.notFound().build()
    }

    @PostMapping
    fun criar(@RequestBody ticket: Ticket): Ticket = ticketService.criar(ticket)

    @DeleteMapping("/{id}")
    fun deletar(@PathVariable id: Long): ResponseEntity<Void> {
        val existente = ticketService.buscarPorId(id)
        return if (existente != null) {
            ticketService.deletar(id)
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}

