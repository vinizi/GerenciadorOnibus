package onibusgerenciador.gerenciador.model
import jakarta.persistence.*
@Entity
data class Ticket(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    var dataViagem: String = "",
    var preco: Double = 0.0,

    @ManyToOne
    @JoinColumn(name = "passageiro_id")
    var passageiro: Passageiro? = null,

    @ManyToOne
    @JoinColumn(name = "onibus_id")
    var onibus: Onibus? = null,

    @ManyToOne
    @JoinColumn(name = "parada_inicial_id")
    var paradaInicial: Parada? = null,

    @ManyToOne
    @JoinColumn(name = "parada_final_id")
    var paradaFinal: Parada? = null,

    var horarioEmbarque: String = ""
)




