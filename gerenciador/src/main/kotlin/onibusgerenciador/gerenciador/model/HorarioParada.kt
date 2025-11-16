package onibusgerenciador.gerenciador.model
import jakarta.persistence.*

@Entity
@Table(name = "horarios_paradas")
data class HorarioParada(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    var horario: String = "",

    @ManyToOne
    @JoinColumn(name = "onibus_id")
    var onibus: Onibus,

    @ManyToOne
    @JoinColumn(name = "parada_id")
    var parada: Parada
)


