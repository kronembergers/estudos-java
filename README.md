# Estudos de Java: Programação Orientada a Objetos

Repositório com os exercícios que faço enquanto estudo Java e Programação Orientada a Objetos (POO). O foco é praticar os fundamentos da linguagem e escrever código organizado e fácil de manter.

## Projetos

Cada projeto fica em uma pasta própria, com o código-fonte completo.

**conta-bancaria**: programa de console que simula uma conta bancária. O usuário informa o número da conta, o titular e, se quiser, um depósito inicial. Depois o programa faz um depósito e um saque, mostrando os dados da conta a cada etapa. Cada saque desconta uma taxa fixa de 5 dólares, além do valor sacado.

**conversor-moedas**: programa de console que calcula quanto se paga em reais para comprar uma quantia em dólares. O usuário informa a cotação do dólar e a quantidade, e o programa aplica 6% de IOF sobre o valor convertido.

Os conceitos de POO praticados são:

- Classes, objetos e atributos
- Encapsulamento, com atributos privados e acesso por métodos
- Construtores e uso da palavra-chave `this`
- Sobrecarga de construtores
- Organização do código em pacotes
- Métodos estáticos e constantes de classe

## Estrutura do repositório

- `conta-bancaria/src/aplicativo`: classe com o método `main`, que lê os dados do usuário e executa o programa.
- `conta-bancaria/src/entity`: classe `entity`, que representa a conta, com os atributos, os construtores e as operações de depósito e saque.
- `conversor-moedas/src/currencyconverter`: classe `Converte`, com a constante do IOF e o método estático de conversão.
- `conversor-moedas/src/orientaçãoObjeto`: classe `Program`, que executa o conversor.
- `bin`, `.settings`, `.classpath` e `.project`, dentro de cada projeto: arquivos gerados pelo Eclipse.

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
3. Vá em File, Open Projects from File System, e selecione a pasta do projeto desejado dentro do repositório.
4. Execute a classe com o método main do projeto desejado: aplicativo na conta bancária ou Program no conversor de moedas.

## Próximos passos

Continuar a trilha do curso com herança, polimorfismo, interfaces e tratamento de exceções.

## Autor

Gabriel Kronemberger, graduando em Engenharia de Software, estudando Java como parte da transição para a área de qualidade e desenvolvimento de software.
