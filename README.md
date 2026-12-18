# Estudos de Java

Repositório com os exercícios que faço enquanto estudo Java, a partir do curso de Java do Nélio Alves. O foco é praticar os fundamentos da linguagem, como vetores e Programação Orientada a Objetos (POO), e escrever código organizado e fácil de manter.

## Projetos

Cada assunto ou projeto fica em uma pasta própria, com o código-fonte completo.

**vetores**: exercício de vetores no console. O usuário informa quantos números vai digitar, depois digita cada um, e o programa calcula e mostra a média das alturas com duas casas decimais.

**conta-bancaria**: programa de console que simula uma conta bancária. O usuário informa o número da conta, o titular e, se quiser, um depósito inicial. Depois o programa faz um depósito e um saque, mostrando os dados da conta a cada etapa. Cada saque desconta uma taxa fixa de 5 dólares, além do valor sacado.

**conversor-moedas**: programa de console que calcula quanto se paga em reais para comprar um valor em dólares. O usuário informa a cotação do dólar e a quantidade, e o programa aplica 6% de IOF sobre o valor convertido.

Os conceitos praticados são:

- Vetores, laços `for` e leitura de dados com `Scanner`
- Classes, objetos e atributos
- Encapsulamento, com atributos privados e acesso por métodos
- Construtores e uso da palavra-chave `this`
- Sobrecarga de construtores
- Organização do código em pacotes
- Métodos estáticos e constantes de classe

## Estrutura do repositório

- `vetores`: exercício de média das alturas, com leitura de valores em um vetor.
- `conta-bancaria/src/aplicativo`: classe com o método `main`, que lê os dados do usuário e executa o programa.
- `conta-bancaria/src/entity`: classe `entity`, que representa a conta, com os atributos, os construtores e as operações de depósito e saque.
- `conversor-moedas/src/currencyconverter`: classe `Converte`, com a constante do IOF e o método estático de conversão.
- `conversor-moedas/src/orientaçãoObjeto`: classe `Program`, que executa o conversor.

Os arquivos gerados pelo Eclipse, como `bin`, `.settings`, `.classpath` e `.project`, não são versionados e ficam listados no `.gitignore`.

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
4. Execute a classe com o método `main` do projeto desejado: `aplicativo` na conta bancária, `Program` no conversor de moedas, ou a classe do exercício na pasta `vetores`.

## Próximos passos

Continuar a trilha do curso com mais exercícios de vetores, herança, polimorfismo, interfaces e tratamento de exceções.

## Autor

Gabriel Kronemberger, graduando em Engenharia de Software, estudando Java como parte da transição para a área de qualidade e desenvolvimento de software.
