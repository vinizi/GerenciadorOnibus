package onibusgerenciador.gerenciador.repository
import onibusgerenciador.gerenciador.model.HorarioParada
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface HorarioParadaRepository : JpaRepository<HorarioParada, Long>
