# Locadora de veículos

## Descrição do sistema

Aplicação de console para cadastrar clientes e veículos, registrar aluguéis e consultar o histórico com descrição e valor total. O programa inicia com dois clientes e dois veículos de exemplo. Os cadastros e aluguéis ficam em listas na memória durante a sessão.

Cada aluguel associa um cliente a um veículo por um número de dias. O usuário escolhe a tarifa e pode incluir GPS, seguro e Proteção Total, permitindo a combinação dos adicionais.

## Tecnologias e pré-requisitos

- JDK 17 para compilar e executar o programa.
- Apache Maven para compilar o projeto.
- A aplicação usa a biblioteca padrão do Java e funciona sem banco de dados.

## Instruções de execução

Na raiz do repositório, compile e execute o programa com os comandos abaixo.

```sh
mvn compile
java -cp target/classes locadora.Main
```

## Exemplos de uso

A sessão abaixo registra um aluguel de sete dias para Ana Souza com tarifa semanal, GPS e seguro. A tarifa semanal aplica 10% de desconto sobre os R$ 840,00 das diárias, o que resulta em R$ 756,00. O GPS soma R$ 30,00 e o seguro soma R$ 50,00.

Ao selecionar um adicional, ele sai das opções daquele aluguel e a lista é renumerada. A opção `0` conclui o aluguel a qualquer momento nessa etapa. Se todos os adicionais forem escolhidos, o aluguel é concluído automaticamente.

```text
$ java -cp target/classes locadora.Main

=== Locadora de veículos ===
1. Cadastrar cliente
2. Cadastrar veículo
3. Listar clientes e veículos
4. Criar aluguel
5. Listar aluguéis realizados
6. Sair
Escolha uma opção: 4

Escolha o cliente
1. Ana Souza (CPF: 000.000.000-01)
2. Bruno Lima (CPF: 000.000.000-02)
Opção: 1

Escolha o veículo
1. Fiat Uno (ABC1D23) - R$ 120,00/dia
2. Hyundai HB20 (DEF4G56) - R$ 150,00/dia
Opção: 1
Quantidade de dias: 7

Escolha a tarifa
1. Diária
2. Semanal
3. Progressiva
4. Premium
Opção: 2

Adicionais disponíveis
1. GPS
2. Seguro
3. Proteção Total
0. Concluir aluguel
Escolha um adicional: 1

Adicionais disponíveis
1. Seguro
2. Proteção Total
0. Concluir aluguel
Escolha um adicional: 1

Adicionais disponíveis
1. Proteção Total
0. Concluir aluguel
Escolha um adicional: 0

Aluguel criado.
Cliente: Ana Souza | Veículo: Fiat Uno | Dias: 7 | Tarifa: Semanal + GPS + Seguro
Valor total: R$ 836,00


=== Locadora de veículos ===
1. Cadastrar cliente
2. Cadastrar veículo
3. Listar clientes e veículos
4. Criar aluguel
5. Listar aluguéis realizados
6. Sair
Escolha uma opção: 5

Aluguéis realizados

Aluguel 1
Cliente: Ana Souza | Veículo: Fiat Uno | Dias: 7 | Tarifa: Semanal + GPS + Seguro
Valor total: R$ 836,00

=== Locadora de veículos ===
1. Cadastrar cliente
2. Cadastrar veículo
3. Listar clientes e veículos
4. Criar aluguel
5. Listar aluguéis realizados
6. Sair
Escolha uma opção: 6
Até logo!
```

## Patterns utilizados

- **Strategy.** `TarifaStrategy` define o contrato de cálculo. `TarifaDiaria` multiplica o valor da diária pelo número de dias. `TarifaSemanal` aplica um desconto de 10% em aluguéis de sete dias ou mais. `TarifaProgressiva` cobra os sete primeiros dias pelo valor cheio e aplica 15% de desconto apenas nos dias excedentes. `TarifaPremium` aplica um acréscimo de 15% para veículos com diária a partir de R$ 140,00. `Aluguel` recebe a estratégia escolhida e delega a ela o cálculo do valor base. Assim, o aluguel pode usar diferentes regras de preço sem concentrar essas regras em uma única classe.
- **Decorator.** `AluguelComponente` define o contrato de descrição e custo. `AluguelBase` representa o aluguel sem adicionais e fornece a descrição e o custo base. `AdicionalDecorator` mantém uma referência ao componente envolvido. `GpsDecorator` e `SeguroDecorator` acrescentam seus nomes à descrição e somam seus preços ao custo. Isso permite combinar adicionais sem criar uma classe para cada combinação.
O `ProtecaoTotalDecorator` acrescenta 10% sobre o custo do componente envolvido e adiciona a identificação da Proteção Total à descrição do aluguel.

O menu lê suas opções das listas `TARIFAS` e `ADICIONAIS` em `Main`. Para disponibilizar uma implementação nova no console, basta acrescentá-la à lista correspondente.

## Declaração de IA

Conforme informado pela equipe, cada integrante usou o Claude Code para gerar o código da sua parte e contribuir para a elaboração deste README. O Codex, assistente da OpenAI baseado no GPT-6, implementou o menu de console e redigiu esta versão do README.

## Contribuição de cada integrante

| Integrante | Nome | Contribuição |
| --- | --- | --- |
| 1 | [Nome do integrante 1] | Entidades e Strategy nos pacotes `locadora.modelo` e `locadora.tarifa`. |
| 2 | [Nome do integrante 2] | Decorator no pacote `locadora.adicional`. |
| 3 | [Nome do integrante 3] | Menu de console em `locadora.Main` e `README.md`. |

## Contribuição de cada integrante (Parte 2)

| Integrante | Nome | Contribuição |
| --- | --- | --- |
| 1 | Rafael Pagnan | Strategy: implementação das classes `TarifaProgressiva` e `TarifaPremium` e integração ao menu. |
| 2 | Filipe Jeremias | Decorator: implementação da classe `ProtecaoTotalDecorator`, adicionando 10% sobre o custo do aluguel e integração ao menu. |
| 3 | Bruno Sabino | Realização dos testes manuais das novas funcionalidades, validação dos cálculos e atualização do README.md. |

## Testes manuais (Parte 2)

Os testes foram realizados pelo menu de console da aplicação,
com compilação e execução pelo terminal do VS Code.

| Funcionalidade | Cenário | Esperado | Obtido | Resultado |
| --- | --- | --- | --- | --- |
| Tarifa Progressiva | Fiat Uno, 8 dias | R$ 942,00 | R$ 942,00 | Aprovado |
| Tarifa Progressiva | Hyundai HB20, 3 dias | R$ 450,00 | R$ 450,00 | Aprovado |
| Tarifa Premium | Hyundai HB20, 3 dias | R$ 517,50 | R$ 517,50 | Aprovado |
| Proteção Total | Fiat Uno, 3 dias, tarifa diária | R$ 396,00 | R$ 396,00 | Aprovado |

Todos os testes realizados apresentaram os resultados
esperados, confirmando o funcionamento das funcionalidades
testadas e sua integração com o menu de console.
