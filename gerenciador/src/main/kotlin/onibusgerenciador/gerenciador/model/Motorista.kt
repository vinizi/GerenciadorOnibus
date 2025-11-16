package onibusgerenciador.gerenciador.model

import jakarta.persistence.*

@Entity
data class Motorista(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    var nome: String,
    var cpf: String,
    var cnh: String,
    var telefone: String,

    @ManyToOne
    @JoinColumn(name = "empresa_id")
    var empresa: Empresa? = null
)


