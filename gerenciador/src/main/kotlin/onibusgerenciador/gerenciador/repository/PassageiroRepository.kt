package onibusgerenciador.gerenciador.repository
import onibusgerenciador.gerenciador.model.Passageiro
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface PassageiroRepository : JpaRepository<Passageiro, Long>
