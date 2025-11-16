package onibusgerenciador.gerenciador.repository
import onibusgerenciador.gerenciador.model.Ticket
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface TicketRepository : JpaRepository<Ticket, Long>
