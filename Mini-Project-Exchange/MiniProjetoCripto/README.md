# Crypto Exchange Simulator
- projeto pessoal realizado no primeiro semestre de ciência da computação

Uma aplicação de terminal desenvolvida em **JavaScript e Node.js** que simula o funcionamento de uma exchange de criptomoedas. O projeto permite criar contas, realizar autenticação, consultar saldos, simular operações de compra e venda de criptomoedas e visualizar o histórico de ordens.

O projeto foi desenvolvido como exercício prático de programação, com foco na aplicação de lógica computacional, manipulação de dados, modularização e construção de sistemas interativos.

## Funcionalidades

### Autenticação e gerenciamento de usuários
- Criação de novas contas.
- Autenticação por login e senha.
- Verificação de usuários já cadastrados.
- Validação de requisitos para criação de senhas.
- Geração de identificadores para usuários.

### Gerenciamento de carteira
- Consulta de saldo em reais (BRL).
- Consulta de saldo em Bitcoin (BTC), Ethereum (ETH) e Solana (SOL).
- Simulação de depósitos em reais.
- Validação de valores informados pelo usuário.

### Operações de compra e venda
- Seleção da criptomoeda desejada.
- Definição da quantidade de criptomoedas.
- Informar o preço unitário em reais.
- Verificação de saldo disponível para as operações.
- Registro de ordens de compra e venda.
- Identificação das operações por número de pedido e horário.

### Histórico de ordens
- Consulta separada de ordens de compra e venda.
- Exibição dos dados das operações.
- Organização das ordens de acordo com o preço unitário.

## Tecnologias utilizadas

| Tecnologia | Aplicação no projeto |
|---|---|
| JavaScript | Linguagem principal |
| Node.js | Ambiente de execução |
| prompt-sync | Entrada de dados pelo terminal |
| CommonJS | Modularização e compartilhamento de funcionalidades |

## Estrutura do projeto

O projeto foi dividido em dois arquivos principais:

- **Arquivo principal:** responsável pelo menu inicial, cadastro de usuários, autenticação e controle de acesso.
- **ExchangeCriptoProject.js:** responsável pelo menu da exchange, gerenciamento de carteira, operações de compra e venda e histórico de ordens.

## Como executar

**1. Clone o repositório:**

```bash
git clone https://github.com/SEU-USUARIO/SEU-REPOSITORIO.git
```

**2. Entre na pasta do projeto:**

```bash
cd SEU-REPOSITORIO
```

**3. Instale a dependência:**

```bash
npm install prompt-sync
```

**4. Execute a aplicação:**

```bash
node NOME-DO-ARQUIVO-PRINCIPAL.js
```

Substitua o nome do arquivo pelo nome utilizado no seu projeto.

## Conceitos de programação aplicados

Durante o desenvolvimento, foram utilizados conceitos importantes de lógica de programação e JavaScript:

- Funções e modularização de código.
- Estruturas condicionais (`if`, `else` e `switch`).
- Estruturas de repetição (`while` e `for`).
- Arrays e manipulação de dados.
- Matrizes para representação de usuários e ordens.
- Validação de entradas fornecidas pelo usuário.
- Manipulação de datas e horários.
- Operações matemáticas e controle de saldos.
- Separação de responsabilidades entre módulos.

## Limitações atuais

Esta aplicação possui finalidade educacional e de simulação. Algumas limitações da versão atual são:

- Os dados são armazenados em memória e não persistem após o encerramento da aplicação.
- Não existe integração com APIs ou mercados reais de criptomoedas.
- Os preços das criptomoedas são informados manualmente pelo usuário.
- O sistema de autenticação é simplificado e não utiliza armazenamento seguro de senhas.
- As operações não representam transações financeiras reais.

## Objetivo do projeto

O principal objetivo foi desenvolver uma aplicação interativa que simulasse funcionalidades básicas de uma exchange, colocando em prática conhecimentos de programação e explorando a organização de um sistema dividido em diferentes responsabilidades.

Este projeto também representa uma etapa da minha evolução como desenvolvedor, servindo como oportunidade para aplicar conceitos aprendidos e identificar pontos de melhoria na estrutura e na implementação do código.
