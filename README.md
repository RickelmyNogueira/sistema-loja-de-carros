# Garagem de Carros
 
Sistema de console em Java para cadastrar carros em uma garagem representada por uma matriz de vagas. Ao finalizar, o programa gera um relatório com os carros cadastrados, a quantidade total e a soma dos preços.
 
## Como funciona
 
1. A garagem é uma matriz `Carro[50][50]`, ou seja, 2.500 vagas.
2. Para cada vaga, o usuário escolhe entre **adicionar um carro (1)** ou **finalizar o programa (2)**.
3. Ao adicionar, são informados nome, marca, cor, país de origem, preço, ano e quilometragem, e o carro é guardado na vaga `[i][j]`.
4. Ao finalizar, o laço é encerrado com `break` rotulado (`loopexterno`) e o relatório é exibido, listando os carros e somando quantidade e preço.
 
Qualquer valor diferente de 1 encerra o cadastro.
 
## Estrutura
 
| Arquivo | Descrição |
|---|---|
| `garagemCarros.java` | Classe principal: menu, cadastro nas vagas e relatório |
| `com/garagemdecarros/entity/Carro.java` | Entidade `Carro` com atributos, construtor, getters e `toString` |

## Conceitos praticados
 
- Matriz de objetos (`Carro[][]`)
- Classe de entidade com construtor, getters e `toString`
- Organização em pacotes (`com.garagemdecarros.entity`)
- Laços `for` aninhados com `break` rotulado
- Verificação de `null` ao percorrer a matriz
- Acumuladores (contador e soma de preços)
- Leitura de dados com `Scanner`
