package onibusgerenciador.gerenciador.service
import onibusgerenciador.gerenciador.model.Empresa
import onibusgerenciador.gerenciador.repository.EmpresaRepository
import org.springframework.stereotype.Service

@Service
class EmpresaService(
    private val empresaRepository: EmpresaRepository
) {

    fun listarTodas(): List<Empresa> =
        empresaRepository.findAll()

    fun buscarPorId(id: Long): Empresa =
        empresaRepository.findById(id).orElseThrow {
            RuntimeException("Empresa com ID $id não encontrada")
        }

    fun criar(empresa: Empresa): Empresa =
        empresaRepository.save(empresa)

    fun atualizar(id: Long, dados: Empresa): Empresa {
        val empresa = buscarPorId(id)
        val novaEmpresa = empresa.copy(
            nome = dados.nome,
            cnpj = dados.cnpj,
            endereco = dados.endereco
        )
        return empresaRepository.save(novaEmpresa)
    }

    fun deletar(id: Long) {
        empresaRepository.delete(buscarPorId(id))
    }
}
