# Desafio de Projeto: Banco Digital com Java e Orientação a Objetos

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Plataforma](https://img.shields.io/badge/Plataforma-DIO-blue?style=for-the-badge)

## Descrição

Este repositório contém a solução para o Desafio de Projeto "Banco Digital com Java e Orientação a Objetos" proposto pela [Digital Innovation One (DIO)](https://www.dio.me/).

O objetivo foi modelar e implementar um sistema bancário simples, aplicando de forma prática os **4 Pilares da Programação Orientada a Objetos (POO)** para criar uma estrutura de código coesa, flexível, reutilizável e segura.

### Funcionalidades Modeladas

O sistema abstrai os seguintes conceitos do domínio bancário:
* Dois tipos de contas: `Conta Corrente` e `Conta Poupança`.
* Funcionalidades comuns: `depositar()`, `sacar()` e `transferir()` (entre contas).
* Geração de extratos individuais para cada conta.

---


## Diagrama UML da Solução

O diagrama abaixo ilustra a arquitetura de classes e interfaces do projeto:

```mermaid
classDiagram
    direction TD
    
    %% O Contrato
    interface IConta {
        <<Interface>>
        +sacar(double valor)
        +depositar(double valor)
        +transferir(double valor, IConta contaDestino)
        +imprimirExtrato()
    }

    %% O Molde Abstrato
    class Conta {
        <<Abstract>>
        #int agencia
        #int numero
        -double saldo
        +sacar(double valor)
        +depositar(double valor)
        +transferir(double valor, IConta contaDestino)
        +getAgencia() int
        +getNumero() int
        +getSaldo() double
        #imprimirInfosComuns()
        +imprimirExtrato()*
    }

    %% As Implementações Concretas
    class ContaCorrente {
        +imprimirExtrato()
    }
    
    class ContaPoupanca {
        +imprimirExtrato()
    }

    %% As Relações
    Conta ..|> IConta : implements
    ContaCorrente --|> Conta : extends
    ContaPoupanca --|> Conta : extends