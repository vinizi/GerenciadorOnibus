package onibusgerenciador.gerenciador.service
import onibusgerenciador.gerenciador.model.Passageiro
import onibusgerenciador.gerenciador.repository.PassageiroRepository
import org.springframework.stereotype.Service

@Service
class PassageiroService(
    private val passageiroRepository: PassageiroRepository
) {

    fun listarTodos(): List<Passageiro> =
        passageiroRepository.findAll()

    fun buscarPorId(id: Long): Passageiro =
        passageiroRepository.findById(id).orElseThrow {
            RuntimeException("Passageiro com ID $id não encontrado")
        }

    fun criar(passageiro: Passageiro): Passageiro =
        passageiroRepository.save(passageiro)

    fun atualizar(id: Long, passageiroAtualizado: Passageiro): Passageiro {
        val passageiro = buscarPorId(id)
        val novoPassageiro = passageiro.copy(
            nome = passageiroAtualizado.nome,
            cpf = passageiroAtualizado.cpf,
            telefone = passageiroAtualizado.telefone
        )
        return passageiroRepository.save(novoPassageiro)
    }

    fun deletar(id: Long) {
        passageiroRepository.delete(buscarPorId(id))
    }
}