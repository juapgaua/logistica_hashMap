# Sistema de Logística com HashMap (Java)

Este projeto implementa um **sistema de logística** utilizando **HashMap** para otimizar o gerenciamento de rotas e endereços de entrega.  
O sistema foi desenvolvido com foco em **boas práticas**, **código modularizado**, **orientação a objetos** e **comentários didáticos**, como parte dos estudos de **Algoritmos, Estrutura de Dados e Tipos Abstratos de Dados (TAD)**.


##  Objetivo do Sistema

A aplicação simula o funcionamento básico de um sistema logístico intermediário, permitindo:

- Cadastro de rotas com tempo estimado, condições da via e histórico de atrasos  
- Cadastro de endereços associados a uma rota existente  
- Busca da rota associada a um endereço  
- Listagem de todas as rotas cadastradas  
- Listagem de todos os endereços cadastrados  
- Identificação da rota mais rápida  
- Menu interativo para facilitar a navegação

A estrutura de dados principal utilizada é o **HashMap**, que permite **acesso rápido (O(1))** às informações, simulando um sistema eficiente de consulta logística.

## Estrutura do Projeto

src/  
├── Main.java -> Contém apenas 1 linha chamando executarPrograma()  
├── Programa.java -> Controla o menu e interações com o usuário  
├── SistemaLogistica.java -> Gerencia os HashMaps e toda a lógica do sistema  
└── Rota.java -> TAD que representa uma rota  

## Conceitos Trabalhados

- Mapas com espalhamento (**HashMap**)
- Tipos Abstratos de Dados (**TAD**)
- Modularização e organização de código
- Entrada e saída com `Scanner`
- Estruturas de decisão e repetição
- Encapsulamento com classes e métodos
- Boas práticas de programação em Java


## Como Executar o Programa

### **1. Compile todos os arquivos**
```bash
javac *.java
```
### **2. Execute o sistema**
```bahs
java Main
```

O menu será exibido no console:

<img width="444" height="215" alt="image" src="https://github.com/user-attachments/assets/58b3a27e-d78e-48f8-880a-73659549c4f4" />


## Funcionalidades

### **Cadastrar Rota**
Inclui dados como:
- Nome da rota
- Tempo estimado (minutos)
- Condições da via
- Histórico de atrasos

### **Cadastrar Endereço**
Associa um endereço a uma rota existente.

### **Buscar Rota de um Endereço**
Exibe todas as informações da rota vinculada.

### **Listar Rotas**
Mostra todas as rotas armazenadas no HashMap.

### **Listar Endereços**
Mostra cada endereço e sua rota associada.

### **Rota Mais Rápida**
Percorre as rotas cadastradas e retorna a de menor tempo estimado.


## Tecnologias Utilizadas

- **Java 8+**
- Estruturas de Dados (HashMap)
- Programação Estruturada e Orientada a Objetos
- VS Code ou qualquer IDE de sua preferência

## Autoria

Projeto desenvolvido por Juliana Apgaua Sant'Ana VIdigalpara fins educacionais como parte dos estudos da disciplina Algoritmos e Estrutura de Dados.


## Licença

Este projeto é livre para uso acadêmico e estudo.
