# Estudos de Java: Programação Orientada a Objetos

Repositório com os exercícios que faço enquanto estudo Java e Programação Orientada a Objetos (POO). O foco é praticar os fundamentos da linguagem e escrever código organizado e fácil de manter.

## Sobre o projeto

O exercício atual é um programa de console que simula uma conta bancária. O usuário informa o número da conta, o titular e, se quiser, um depósito inicial. Depois o programa faz um depósito e um saque, mostrando os dados da conta a cada etapa. Cada saque desconta uma taxa fixa de 5 dólares, além do valor sacado. Os conceitos de POO praticados são:

- Classes, objetos e atributos
- Encapsulamento, com atributos privados e acesso por métodos
- Construtores e uso da palavra-chave `this`
- Sobrecarga de construtores
- Organização do código em pacotes

## Estrutura do repositório

- `src/aplicativo`: classe com o método `main`, que lê os dados do usuário e executa o programa.
- `src/entity`: classe `entity`, que representa a conta, com os atributos, os construtores e as operações de depósito e saque.
- `bin`, `.settings`, `.classpath` e `.project`: arquivos gerados pelo Eclipse.

## Tecnologias e ferramentas

- Java (JDK)
- Eclipse IDE
- Git e GitHub para versionamento

## Como executar

1. Clone o repositório:

```bash
git clone https://github.com/kronembergers/estudos-java.git
```

2. Abra o Eclipse IDE.
3. Vá em File, Open Projects from File System, e selecione a pasta do projeto.
4. Execute a classe desejada dentro do pacote `aplicativo`.

## Próximos passos

Continuar a trilha do curso com herança, polimorfismo, interfaces e tratamento de exceções.

## Autor

Gabriel Kronemberger, graduando em Engenharia de Software, estudando Java como parte da transição para a área de qualidade e desenvolvimento de software.
