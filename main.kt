// Níveis de dificuldade
enum class Nivel { BASICO, INTERMEDIARIO, AVANCADO }

// Representa um conteúdo educacional
data class ConteudoEducacional(
    val nome: String,
    val duracao: Int
)

// Representa uma formação
data class Formacao(
    val nome: String,
    val conteudos: List<ConteudoEducacional>
) {
    val inscritos = mutableListOf<String>()
    
    fun matricular(aluno: String) {
        inscritos.add(aluno)
    }
}

fun main() {
    // Criando conteúdos
    val conteudo1 = ConteudoEducacional("Kotlin Básico", 10)
    val conteudo2 = ConteudoEducacional("POO em Kotlin", 8)
    
    // Criando formação
    val formacao = Formacao(
        nome = "Formação Kotlin",
        conteudos = listOf(conteudo1, conteudo2)
    )
    
    // Matriculando alunos
    formacao.matricular("João")
    formacao.matricular("Maria")
    
    // Exibindo informações
    println("Formação: ${formacao.nome}")
    println("Total de alunos: ${formacao.inscritos.size}")
}