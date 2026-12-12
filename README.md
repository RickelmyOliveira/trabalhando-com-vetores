# Experimento Um: Vetor, Ordenação e Contagem de Caracteres
 
Exercício de Java sobre vetores. O programa lê um vetor de inteiros, exibe os valores na ordem digitada, depois em ordem crescente, e por fim conta os caracteres de uma frase.
 
## Como funciona
 
1. O usuário informa o tamanho do vetor e digita cada elemento.
2. O método `exibirVetor` mostra os valores na ordem digitada.
3. O método `exebirVetorDeModoCrescente` ordena o vetor trocando os elementos de posição e exibe o resultado.
4. O usuário digita uma frase ou palavra e o programa mostra quantos caracteres ela possui, com `length()`.
 
## Estrutura
 
| Arquivo | Descrição |
|---|---|
| `experimentoUm.java` | Classe principal com a leitura do vetor, os métodos de exibição e a contagem de caracteres |

## Conceitos praticados
 
- Declaração e preenchimento de vetores
- Laços `for` aninhados para ordenação
- Troca de valores com variável auxiliar
- Métodos estáticos que recebem vetores como parâmetro
- Método `length()` da classe `String`
- Tratamento do buffer do `Scanner` com `nextLine()`

- # Experimento Dois: Transformando um Vetor
 
Programa em Java que lê um vetor de inteiros e gera um segundo vetor aplicando uma regra a cada elemento, de acordo com ele ser par ou ímpar.
 
## Como funciona
 
1. O usuário informa o tamanho do vetor e digita cada elemento.
2. Para cada posição, o programa aplica a regra:
   - **número par:** o valor é multiplicado por 2;
   - **número ímpar:** o valor é elevado ao quadrado.
3. O vetor original e o novo vetor são exibidos na tela.
 
## Estrutura
 
| Arquivo | Descrição |
|---|---|
| `experimentoDois.java` | Classe principal: lê o vetor, aplica a regra e exibe os resultados |

## Conceitos praticados
 
- Criação de dois vetores com o mesmo tamanho
- Operador de resto (`%`) para verificar par e ímpar
- Estrutura condicional `if / else`
- Potência com `Math.pow` e conversão com cast `(int)`
- Percorrer vetores com `for`

- # Experimento Três: Inverter uma Palavra
 
Programa curto em Java que recebe uma palavra digitada pelo usuário e a exibe de trás para frente.
 
## Como funciona
 
1. O usuário digita uma palavra.
2. O texto é convertido em um vetor de caracteres com `toCharArray()`.
3. Um laço `for` percorre o vetor da última posição até a primeira, imprimindo cada caractere.
 
## Estrutura
 
| Arquivo | Descrição |
|---|---|
| `experimentoTres.java` | Classe principal: lê a palavra e a imprime invertida |

## Conceitos praticados
 
- Conversão de `String` para `char[]` com `toCharArray()`
- Laço `for` decrescente
- Uso de `System.out.print` para imprimir na mesma linha
- Leitura de texto com `Scanner`
