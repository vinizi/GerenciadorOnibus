package onibusgerenciador.gerenciador.repository
import onibusgerenciador.gerenciador.model.Onibus
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface OnibusRepository : JpaRepository<Onibus, Long>
