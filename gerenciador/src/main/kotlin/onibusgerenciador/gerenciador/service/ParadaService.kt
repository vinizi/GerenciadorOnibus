package onibusgerenciador.gerenciador.service
import onibusgerenciador.gerenciador.model.Parada
import onibusgerenciador.gerenciador.repository.ParadaRepository
import org.springframework.stereotype.Service

@Service
class ParadaService(
    private val paradaRepository: ParadaRepository
) {

    fun listarTodas(): List<Parada> =
        paradaRepository.findAll()

    fun buscarPorId(id: Long): Parada =
        paradaRepository.findById(id).orElseThrow {
            RuntimeException("Parada com ID $id não encontrada")
        }

    fun criar(parada: Parada): Parada =
        paradaRepository.save(parada)

    fun atualizar(id: Long, dados: Parada): Parada {
        val parada = buscarPorId(id)
        val novaParada = parada.copy(
            nome = dados.nome,
            endereco = dados.endereco
        )
        return paradaRepository.save(novaParada)
    }

    fun deletar(id: Long) {
        paradaRepository.delete(buscarPorId(id))
    }
}
