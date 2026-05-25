# Algoritmos dos Números e Criptografia RSA em Java

Sistema desenvolvido em Java com foco na implementação prática de algoritmos matemáticos aplicados à Teoria dos Números e à Criptografia Assimétrica RSA.

---

# Sobre o Projecto

Este projecto foi desenvolvido no âmbito académico da disciplina de Algoritmos e Estruturas de Dados, com o objectivo de demonstrar a aplicação prática de conceitos matemáticos fundamentais utilizados na computação moderna e na segurança digital.

O sistema implementa diversos algoritmos clássicos da Teoria dos Números utilizando Java Console, permitindo executar operações matemáticas, aritmética modular e processos criptográficos relacionados ao algoritmo RSA.

---

# Funcionalidades Implementadas

- Cálculo do Máximo Divisor Comum (MDC)
- Algoritmo de Euclides
- Teste de Primalidade
- Factorização de números inteiros
- Verificação de Congruências
- Pequeno Teorema de Fermat
- Teorema Chinês do Resto
- Função Totiente de Euler
- Sistema RSA com:
  - geração automática de chaves;
  - cifragem;
  - decifragem;
  - exponenciação modular optimizada.

---

# Tecnologias Utilizadas

- Java
- IntelliJ IDEA
- GitHub
- Programação Orientada a Objectos

---

# Estrutura do Projecto

```text
src/
│
├── euler/
│   └── TotienteEuler.java
│
├── euclides/
│   └── Euclides.java
│
├── factorizacao/
│   └── FactorizacaoInteiros.java
│
├── modular/
│   ├── Congruencia.java
│   ├── Fermat.java
│   └── TeoremaChinesResto.java
│
├── primalidade/
│   └── Primalidade.java
│
├── rsa/
│   └── RSA.java
│
└── Main.java
```

---

# Execução do Sistema

## 1. Abrir o projecto no IntelliJ IDEA

- Abrir o IntelliJ;
- Seleccionar:
  ```text
  Open Project
  ```
- Escolher a pasta do projecto.

---

## 2. Executar o sistema

Executar o ficheiro:

```text
Main.java
```

---

## 3. Escolher uma funcionalidade

O sistema apresentará um menu contendo todos os algoritmos disponíveis.

---

# Exemplo de Execução RSA

## Entrada

```text
Digite um número primo p: 11
Digite um número primo q: 13
Digite a mensagem numérica: 9
```

---

## Saída

```text
=========== RESULTADOS RSA ===========

p = 11
q = 13

n = 143

φ(n) = 120

Chave pública (e,n) = (7,143)

Chave privada (d,n) = (103,143)

Mensagem original = 9

Mensagem cifrada = 48

Mensagem decifrada = 9
```

---

# Conceitos Matemáticos Aplicados

O projecto aborda conceitos importantes da Matemática Discreta e da Criptografia, incluindo:

- números primos;
- coprimalidade;
- congruências;
- aritmética modular;
- função totiente;
- exponenciação modular;
- criptografia assimétrica.

---

# Objectivo Académico

Desenvolver competências teóricas e práticas relacionadas à implementação computacional de algoritmos matemáticos aplicados à segurança da informação.

---

# Melhorias Implementadas no RSA

A versão actual do RSA possui melhorias em relação à implementação inicial:

- geração automática da chave pública;
- cálculo automático da chave privada;
- verificação de números primos;
- exponenciação modular optimizada;
- entrada dinâmica de dados;
- cifragem e decifragem automáticas.

---

# Possíveis Melhorias Futuras

- Interface gráfica em JavaFX;
- suporte para mensagens textuais no RSA;
- geração automática de números primos grandes;
- implementação do teste Miller-Rabin;
- optimização criptográfica;
- versão Web do sistema.

---

# Autores

- André Miguel Kasowa Mateus  
- Ana Guedes Delícia Paulo  
- Ferrão Lunga Mário  
- Marcelina Kuxiquissa Quimbungo  
- Ndunguini Dias Alberto

---

# Curso

Licenciatura em Engenharia Informática

---

# Disciplina

Algoritmos e Estruturas de Dados

---

# Tema do Projecto

Algoritmos dos Números: Fundamentos Matemáticos, Implementação em Java e Aplicações em Criptografia Assimétrica RSA

---

# Considerações Finais

O desenvolvimento deste projecto permitiu consolidar conhecimentos relacionados à Teoria dos Números, Programação em Java e Criptografia Assimétrica, demonstrando a relação directa entre matemática e computação moderna.

Além disso, o projecto proporcionou experiência prática na implementação de algoritmos, organização de código, utilização do GitHub e aplicação de conceitos fundamentais da Engenharia Informática.
