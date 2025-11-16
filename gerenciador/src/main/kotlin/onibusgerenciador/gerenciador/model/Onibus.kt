package onibusgerenciador.gerenciador.model

import jakarta.persistence.*

@Entity
data class Onibus(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    var modelo: String,
    var capacidade: Int,
    var placa: String,
    var cor: String,
    var numero: Int,

    @ManyToOne
    @JoinColumn(name = "empresa_id")
    var empresa: Empresa? = null
)


