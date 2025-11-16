package onibusgerenciador.gerenciador.service
import onibusgerenciador.gerenciador.model.HorarioParada
import onibusgerenciador.gerenciador.repository.HorarioParadaRepository
import org.springframework.stereotype.Service

@Service
class HorarioParadaService(
    private val horarioParadaRepository: HorarioParadaRepository
) {

    fun listarTodos(): List<HorarioParada> =
        horarioParadaRepository.findAll()

    fun buscarPorId(id: Long): HorarioParada =
        horarioParadaRepository.findById(id).orElseThrow {
            RuntimeException("Horário-Parada com ID $id não encontrado")
        }

    fun criar(horarioParada: HorarioParada): HorarioParada =
        horarioParadaRepository.save(horarioParada)

    fun atualizar(id: Long, dados: HorarioParada): HorarioParada {
        val existente = buscarPorId(id)
        val atualizado = existente.copy(
            horario = dados.horario,
            onibus = dados.onibus,
            parada = dados.parada
        )
        return horarioParadaRepository.save(atualizado)
    }

    fun deletar(id: Long) {
        horarioParadaRepository.delete(buscarPorId(id))
    }
}

