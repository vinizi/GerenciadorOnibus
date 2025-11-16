package onibusgerenciador.gerenciador.service
import onibusgerenciador.gerenciador.model.Onibus
import onibusgerenciador.gerenciador.repository.OnibusRepository
import org.springframework.stereotype.Service

@Service
class OnibusService(
    private val onibusRepository: OnibusRepository
) {

    fun listarTodos(): List<Onibus> =
        onibusRepository.findAll()

    fun buscarPorId(id: Long): Onibus =
        onibusRepository.findById(id).orElseThrow {
            RuntimeException("Ônibus com ID $id não encontrado")
        }

    fun criar(onibus: Onibus): Onibus =
        onibusRepository.save(onibus)

    fun atualizar(id: Long, dados: Onibus): Onibus {
        val existente = buscarPorId(id)
        val atualizado = existente.copy(
            numero = dados.numero,
            capacidade = dados.capacidade,
            empresa = dados.empresa
        )
        return onibusRepository.save(atualizado)
    }

    fun deletar(id: Long) {
        onibusRepository.delete(buscarPorId(id))
    }
}
