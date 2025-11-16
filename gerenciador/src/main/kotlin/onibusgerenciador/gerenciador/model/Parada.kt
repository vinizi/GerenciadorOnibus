package onibusgerenciador.gerenciador.model

import jakarta.persistence.*

@Entity
data class Parada(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    var nome: String = "",
    var rua: String = "",
    var latitude: Double = 0.0,
    var longitude: Double = 0.0,
    var endereco: String = ""
)

