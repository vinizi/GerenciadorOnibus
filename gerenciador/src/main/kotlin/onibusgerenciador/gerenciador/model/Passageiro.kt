package onibusgerenciador.gerenciador.model

import jakarta.persistence.*

@Entity
data class Passageiro(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    var nome: String,
    var email: String,
    var senha: String,
    var cpf: String,
    var telefone: String
)


