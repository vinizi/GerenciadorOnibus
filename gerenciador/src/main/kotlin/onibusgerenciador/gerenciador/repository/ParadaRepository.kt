package onibusgerenciador.gerenciador.repository
import onibusgerenciador.gerenciador.model.Parada
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface ParadaRepository : JpaRepository<Parada, Long> {
    fun findByRuaContainingIgnoreCase(rua: String): List<Parada>
}
