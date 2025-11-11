# Formações Educacionais DIO - Kotlin

Projeto simples em Kotlin que simula o sistema de formações educacionais da DIO usando Programação Orientada a Objetos (POO).

## 📖 Sobre o Projeto

Este projeto foi desenvolvido como desafio de código do bootcamp da DIO para praticar os conceitos básicos de POO em Kotlin.

## 🛠️ Tecnologias

- Kotlin

## 📚 Conceitos Aplicados

- Classes e Data Classes
- Enum
- Listas Mutáveis
- Encapsulamento

## 🗂️ Estrutura do Código

- **Nivel**: Enum que define os níveis (BASICO, INTERMEDIARIO, AVANCADO)
- **ConteudoEducacional**: Representa um curso com nome e duração
- **Formacao**: Representa uma formação que agrupa conteúdos e gerencia alunos inscritos

## ▶️ Como Executar

1. Certifique-se de ter o Kotlin instalado
2. Compile e execute o código:
```bash
kotlinc main.kt -include-runtime -d main.jar
java -jar main.jar
```

## 📝 Exemplo de Uso
```kotlin
val conteudo = ConteudoEducacional("Kotlin Básico", 10)
val formacao = Formacao("Formação Kotlin", listOf(conteudo))
formacao.matricular("João")
```

## 👨‍💻 Autor

Fábio Vergílio Nucci
