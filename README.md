# Gerenciador de Usuários

Aplicação de gerenciamento de usuários desenvolvida em Java, com foco na aplicação de conceitos de Programação Orientada a Objetos, manipulação de coleções e tratamento de exceções.

## Sobre o projeto

O Gerenciador de Usuários é uma aplicação executada via terminal que permite realizar operações básicas de gerenciamento de usuários, oferecendo funcionalidades de cadastro, consulta, listagem e remoção.

O projeto foi desenvolvido com o objetivo de consolidar conceitos fundamentais da linguagem Java e boas práticas de organização e estruturação de código.

## Funcionalidades

- **Cadastro de usuários:** criação de usuários com suas respectivas informações.
- **Listagem:** exibição dos usuários cadastrados.
- **Busca por e-mail:** localização de usuários por meio do endereço de e-mail.
- **Remoção:** exclusão de usuários cadastrados.
- **Validação de dados:** verificação das informações fornecidas durante o cadastro.
- **Tratamento de exceções:** identificação e tratamento de situações inválidas durante a execução.

## Tecnologias e conceitos

- **Java**
- Programação Orientada a Objetos (POO).
- Classes, objetos e construtores.
- Encapsulamento e modificadores de acesso.
- Collections: `ArrayList`.
- Estruturas de repetição e condicionais.
- Tratamento de exceções (`try-catch`).
- Exceções personalizadas.
- Validação de dados.

## Estrutura do projeto

```text
gerenciador-usuarios-java/
│
├── gerenciamento_usuarios/
│   ├── GerenciadorUsuarios.java
│   ├── Main.java
│   └── Usuario.java
│
└── README.md
```

## Como executar

### Pré-requisitos

- JDK instalado.
- Terminal ou ambiente de desenvolvimento Java, como IntelliJ IDEA ou VS Code.

### Compilação

Na pasta raiz do projeto, execute:

```bash
javac gerenciamento_usuarios/*.java
```

### Execução

```bash
java gerenciamento_usuarios.Main
```

## Objetivo de aprendizagem

Este projeto foi desenvolvido como parte dos meus estudos em Backend com Java, com o objetivo de consolidar conhecimentos em Programação Orientada a Objetos, manipulação de coleções, validação de dados e tratamento de exceções.
