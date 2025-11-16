package onibusgerenciador.gerenciador.service
import onibusgerenciador.gerenciador.model.Motorista
import onibusgerenciador.gerenciador.repository.MotoristaRepository
import org.springframework.stereotype.Service

@Service
class MotoristaService(
    private val motoristaRepository: MotoristaRepository

) {

    fun listarTodos(): List<Motorista> =
        motoristaRepository.findAll()

    fun buscarPorId(id: Long): Motorista =
        motoristaRepository.findById(id).orElseThrow {
            RuntimeException("Motorista com ID $id não encontrado")
        }

    fun criar(motorista: Motorista): Motorista =
        motoristaRepository.save(motorista)

    fun atualizar(id: Long, motoristaAtualizado: Motorista): Motorista {
        val motorista = buscarPorId(id)
        val novoMotorista = motorista.copy(
            nome = motoristaAtualizado.nome,
            cnh = motoristaAtualizado.cnh,
            telefone = motoristaAtualizado.telefone
        )
        return motoristaRepository.save(novoMotorista)
    }

    fun deletar(id: Long) {
        motoristaRepository.delete(buscarPorId(id))
    }
}
