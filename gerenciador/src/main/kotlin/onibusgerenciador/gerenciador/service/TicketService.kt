package onibusgerenciador.gerenciador.service
import onibusgerenciador.gerenciador.model.Ticket
import onibusgerenciador.gerenciador.repository.TicketRepository
import org.springframework.stereotype.Service

@Service
class TicketService(
    private val ticketRepository: TicketRepository
) {

    fun listarTodos(): List<Ticket> =
        ticketRepository.findAll()

    fun buscarPorId(id: Long): Ticket =
        ticketRepository.findById(id).orElseThrow {
            RuntimeException("Ticket com ID $id não encontrado")
        }

    fun criar(ticket: Ticket): Ticket =
        ticketRepository.save(ticket)

    fun atualizar(id: Long, ticketAtualizado: Ticket): Ticket {
        val ticket = buscarPorId(id)
        val novoTicket = ticket.copy(
            passageiro = ticketAtualizado.passageiro,
            onibus = ticketAtualizado.onibus,
            dataViagem = ticketAtualizado.dataViagem,
            preco = ticketAtualizado.preco
        )
        return ticketRepository.save(novoTicket)
    }

    fun deletar(id: Long) {
        val ticket = buscarPorId(id)
        ticketRepository.delete(ticket)
    }
}
