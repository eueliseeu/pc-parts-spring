# Montagem do PC

Montei este projeto por uma razão pessoal: o computador que planejei acabou ficando acima do orçamento que eu havia previsto.

Como estou seguindo o caminho do desenvolvimento mobile, atualmente uso um notebook que não consegue rodar o emulador de Android com bom desempenho. Por isso, tenho feito os testes diretamente no meu celular, mas o notebook também tem dificuldade para suportar as IDEs necessárias no dia a dia.

Quero montar um computador que sirva tanto para trabalho quanto para diversão. Esta lista de hardwares representa a configuração que desejo ter e este projeto vai me ajudar a validar meus conhecimentos, planejar as compras e acompanhar cada etapa da montagem. Assim, a cada peça adquirida, fico mais perto de transformar esse objetivo em realidade.

O projeto foi desenvolvido como estudo de uma API REST com Spring Boot, integrada a uma interface simples em HTML, CSS e JavaScript.

## Funcionalidades

- Cadastro de peças com nome, categoria, preço e status de compra;
- Listagem de todas as peças cadastradas;
- Edição das informações e do status de compra;
- Remoção de peças;
- Resumo financeiro com:
  - valor total da montagem;
  - total já gasto;
  - valor restante para concluir o PC.

> Os dados são mantidos em memória. Ao reiniciar a aplicação, os registros são apagados.

## Tecnologias

- Java 21
- Spring Boot
- Maven
- HTML5, CSS3 e JavaScript
- Fetch API

## Pré-requisitos

- JDK 17 ou superior (o projeto utiliza Java 21);
- Maven 3.9 ou superior.

Confira as versões instaladas:

```bash
java -version
mvn -version
```

## Como executar

1. Clone o repositório e entre na pasta do projeto:

   ```bash
   git clone <URL_DO_REPOSITORIO>
   cd montagem-do-pc-spring-boot-rest
   ```

2. Inicie a aplicação:

   ```bash
   mvn spring-boot:run
   ```

3. Acesse a interface no navegador:

   [http://localhost:8080](http://localhost:8080)

Para encerrar a aplicação, use `Ctrl + C` no terminal.

## API REST

Base URL: `http://localhost:8080/api/parts`

| Método | Rota | Descrição |
| --- | --- | --- |
| `GET` | `/api/parts` | Lista todas as peças |
| `POST` | `/api/parts` | Cadastra uma nova peça |
| `PUT` | `/api/parts/{id}` | Atualiza uma peça ou altera seu status de compra |
| `DELETE` | `/api/parts/{id}` | Remove uma peça |
| `GET` | `/api/parts/summary` | Retorna o resumo financeiro |

### Modelo de dados

```json
{
  "id": 1,
  "name": "RTX 4070",
  "category": "GPU",
  "price": 3200.00,
  "purchased": false
}
```

O campo `id` é gerado pela aplicação e não deve ser enviado ao criar uma nova peça.

### Exemplos de requisições

Criar uma peça:

```bash
curl -X POST http://localhost:8080/api/parts \
  -H "Content-Type: application/json" \
  -d '{
    "name": "RTX 4070",
    "category": "GPU",
