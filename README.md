# 📚 Desafio - Lista Dinâmica em Java

Este repositório contém a resolução do desafio da disciplina **Linguagem de Programação (SPTech, 2025/2)**, cujo objetivo é implementar uma lista dinâmica semelhante ao `ArrayList` em Java.

---

## 🔎 O que é um ArrayList?

Um **ArrayList** é uma lista baseada em array redimensionável.  
Ele mantém a ordem de inserção, permite elementos duplicados e também valores `null`.

**Principais características:**
- Acesso por índice
- Inserção no fim
- Inserções/remoções no meio exigem deslocamentos (shifts)
- Diferença entre **capacidade** (tamanho do array interno) e **tamanho lógico** (quantidade de elementos armazenados)
- Crescimento automático do array interno quando cheio (neste desafio, capacidade cresce em 1.5x)

---

## 🛠️ Estrutura da Lista

- Armazena elementos em um array interno de `String` chamado `elements`
- Número de posições ocupadas controlado por `numElements`
- Capacidade inicial: **10**
- Crescimento da capacidade:  
  ```java
  novoTamanho = tamanhoAntigo + (tamanhoAntigo >> 1);
  // equivalente a tamanhoAntigo * 1.5
