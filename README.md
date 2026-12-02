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
- **Decorator.** `AluguelComponente` define o contrato de descrição e custo. `AluguelBase` representa o aluguel sem adicionais e fornece a descrição e o custo base. `AdicionalDecorator` mantém uma referência ao componente envolvido. `GpsDecorator` e `SeguroDecorator` acrescentam seus nomes à descrição e somam seus preços ao custo. Isso permite combinar adicionais sem criar uma classe para cada combinação. O `ProtecaoTotalDecorator` acrescenta 10% sobre o custo acumulado até a sua seleção. A ordem dos adicionais pode alterar o total.

O menu lê suas opções das listas `TARIFAS` e `ADICIONAIS` em `Main`. Para disponibilizar uma implementação nova no console, basta acrescentá-la à lista correspondente.

## Declaração de IA

Na Parte 1, a equipe registrou o uso do Claude Code para gerar código e ajudar na documentação. O Codex (GPT-6) foi usado para implementar o menu de console e redigir o README original. Também auxiliou na atualização dos créditos e dos exemplos de execução após o merge do PR #1.

## Contribuição de cada integrante (Parte 1)

| Integrante | Nome | Contribuição |
| --- | --- | --- |
| 1 | Vitor Baschiroto | Entidades e Strategy nos pacotes `locadora.modelo` e `locadora.tarifa`. |
| 2 | Pedro Afonso Cardoso Barato | Decorator no pacote `locadora.adicional`. |
| 3 | Gabriel Matiola Pagnan | Menu de console em `locadora.Main` e `README.md`. |

## Contribuição de cada integrante (Parte 2)

| Integrante | Nome | Contribuição |
| --- | --- | --- |
| 1 | Rafael Pagnan | Strategy: implementação das classes `TarifaProgressiva` e `TarifaPremium`, integração ao menu e atualização do README. |
| 2 | Filipe Jeremias | Decorator: implementação da classe `ProtecaoTotalDecorator`, integração ao menu e acréscimo de 10% sobre o custo acumulado no momento da seleção. |
| 3 | Bruno Sabino | Realização dos testes manuais das novas funcionalidades, validação dos cálculos e atualização do README.md. |

## Testes manuais (Parte 2)

Compile e execute o programa conforme as instruções acima. Em cada cenário, comece no menu principal e digite um valor por vez. Nos testes com veículos cadastrados, inicie uma nova sessão para que o veículo de teste seja a opção 3.

| Cenário | Sequência no menu | Total esperado |
| --- | --- | --- |
| Progressiva, Fiat Uno, 7 dias | `4 → 1 → 1 → 7 → 3 → 0` | R$ 840,00 |
| Progressiva, Fiat Uno, 8 dias | `4 → 1 → 1 → 8 → 3 → 0` | R$ 942,00 |
| Progressiva, Hyundai HB20, 3 dias | `4 → 1 → 2 → 3 → 3 → 0` | R$ 450,00 |
| Premium, Hyundai HB20, 3 dias | `4 → 1 → 2 → 3 → 4 → 0` | R$ 517,50 |
| Premium, veículo a R$ 139,99 por dia, 3 dias | `2 → TST1234 → Teste → 139,99 → 4 → 1 → 3 → 3 → 4 → 0` | R$ 419,97 |
| Premium, veículo a R$ 140,00 por dia, 3 dias | `2 → TST1234 → Teste → 140,00 → 4 → 1 → 3 → 3 → 4 → 0` | R$ 483,00 |
| Diária, Fiat Uno, 3 dias, só Proteção Total | `4 → 1 → 1 → 3 → 1 → 3 → 0` | R$ 396,00 |
| Diária, Fiat Uno, 3 dias, GPS primeiro | `4 → 1 → 1 → 3 → 1 → 1 → 2 → 0` | R$ 429,00 |
| Diária, Fiat Uno, 3 dias, Proteção Total primeiro | `4 → 1 → 1 → 3 → 1 → 3 → 1 → 0` | R$ 426,00 |

Nos dois últimos casos, o aluguel começa em R$ 360,00. Quando o GPS entra primeiro, a Proteção Total aplica 10% sobre R$ 390,00. Na ordem inversa, ela aplica 10% sobre R$ 360,00, e o GPS soma R$ 30,00 ao final.
