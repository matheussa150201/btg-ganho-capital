# Ganho Capital - API de Cálculo de Impostos sobre Operações de Compra e Venda

## Descrição

Este projeto implementa uma API REST para cálculo de impostos sobre operações de compra e venda de ativos, considerando regras específicas de isenção, prejuízo acumulado, preço médio e alíquota tributária.

A API aceita como entrada uma lista simples ou uma lista de listas de operações financeiras, contendo o tipo da operação (`buy` ou `sell`), custo unitário e quantidade, e retorna o cálculo do imposto devido para cada operação.

---

## Funcionalidades

- Receber operações financeiras em formato JSON (lista simples ou lista de listas).
- Calcular o imposto para cada operação, aplicando:
    - Limite de isenção mensal (operações até R$20.000,00 isentas).
    - Controle de preço médio e quantidade total para cálculo correto de lucro/prejuízo.
    - Acúmulo de prejuízo para compensação futura.
    - Aplicação da alíquota de 20% sobre lucro tributável.
- Resposta estruturada com valores de imposto calculado.
- Tratamento e validação de entrada JSON com mensagens claras em caso de erro.
- Documentação Swagger/OpenAPI integrada para fácil teste e visualização dos endpoints.

---

## Como rodar a aplicação

1. Extraia o conteúdo do arquivo ZIP em uma pasta de sua preferência.

2. Coloque no seu editor de texto preferido - indico o INTELLIJ.

3. Adicione como um projeto maven

4. Adicione o java 21

5. Vai na classe Application e execute o serviço, assim podendo ser testado pelo swagger.
: http://localhost:8080/swagger-ui.html


## Estrutura do Projeto : 

controller/OperationController.java: Controller REST que recebe as requisições, valida e delega para a service.

service/GanhoCapitalService.java: Implementação da lógica de cálculo de impostos.

dto/request/OperationRequest.java: DTO representando a operação financeira.

dto/response/TaxResponse.java: DTO com o resultado do cálculo do imposto.

util/OperationRequestParser.java: Utilitário para converter e validar JSON de entrada.

i18n/: Arquivos de mensagens para internacionalização e mensagens de erro.

config/: Configurações relacionadas ao Swagger e Spring (se aplicável).

## Exemplo de Payload JSON Aceito
Lista simples:

json
Copiar
Editar
[
  {
    "operation": "buy",
    "unitCost": 10.00,
    "quantity": 100
  },
  {
    "operation": "sell",
    "unitCost": 15.00,
    "quantity": 50
  }
]
Lista de listas:

json
Copiar
Editar
[
  [
    {
      "operation": "buy",
      "unitCost": 10.00,
      "quantity": 100
    },
    {
      "operation": "sell",
      "unitCost": 15.00,
      "quantity": 50
    }
  ],
  [
    {
      "operation": "buy",
      "unitCost": 20.00,
      "quantity": 200
    }
  ]
]
## Regras de Negócio
O preço médio é recalculado após cada compra.

Lucro é calculado na venda considerando o preço médio.

Prejuízos acumulados podem compensar lucros futuros.

Operações com valor total até R$ 20.000,00 são isentas de imposto.

A alíquota de imposto sobre lucro tributável é de 20%.

## Cenários de Teste
CASO 1 :
![Logo do Projeto](src/main/resources/img/caso1.png)

CASO 2 :
![Logo do Projeto](src/main/resources/img/caso2.png)

CASO 1/2 :
![Logo do Projeto](src/main/resources/img/caso3.png)

CASO 3 :
![Logo do Projeto](src/main/resources/img/caso4.png)

CASO 4 :
![Logo do Projeto](src/main/resources/img/caso5.png)

CASO 5 :
![Logo do Projeto](src/main/resources/img/caso6.png)

CASO 6 :
![Logo do Projeto](src/main/resources/img/caso7.png)

CASO 7 :
![Logo do Projeto](src/main/resources/img/caso8.png)

CASO 8 :
![Logo do Projeto](src/main/resources/img/caso2.png)


## Contato
Autor: Matheus Sá de Jesus Crepaldi
Este código foi entregue exclusivamente para fins de avaliação no processo seletivo da empresa BTG.
Não deve ser copiado, reutilizado ou distribuído sem autorização expressa do autor.

## Licença
Este projeto é fornecido para avaliação e não deve ser utilizado fora do contexto do processo seletivo.