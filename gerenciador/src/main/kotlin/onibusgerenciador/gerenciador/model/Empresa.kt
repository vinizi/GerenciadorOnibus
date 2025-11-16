package onibusgerenciador.gerenciador.model

import jakarta.persistence.*


@Entity
data class Empresa(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    var nome: String,
    var cnpj: String,
    var endereco: String,

    @OneToMany(mappedBy = "empresa", cascade = [CascadeType.ALL], fetch = FetchType.LAZY)
    var onibus: MutableList<Onibus> = mutableListOf()
)

