package onibusgerenciador.gerenciador.repository
import onibusgerenciador.gerenciador.model.Motorista
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface MotoristaRepository : JpaRepository<Motorista, Long>
