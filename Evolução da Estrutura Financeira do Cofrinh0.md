# ÉPICO — Evolução da Estrutura Financeira do Cofrinh0

## Objetivo

Expandir as funcionalidades financeiras existentes do sistema Cofrinh0, introduzindo o conceito de contas financeiras, cofrinhos (metas financeiras), orçamentos mensais e automatização do pagamento de faturas.

Esta evolução exigirá adequações em funcionalidades já existentes, especialmente:

* cadastro de movimentações;
* cadastro de cartões;
* controle de faturas;
* dashboard financeiro;
* cálculos de saldo.

---

# RF020 — Cadastro de Contas Financeiras

## Tipo

Nova funcionalidade.

## Descrição

O sistema deverá permitir o cadastro e gerenciamento de contas financeiras dentro de um Espaço Financeiro.

O objetivo é possibilitar a organização dos recursos financeiros conforme sua origem ou localização.

## Justificativa

Atualmente o sistema registra movimentações financeiras sem identificar onde os recursos estão armazenados.

Com esta funcionalidade será possível controlar:

* contas correntes;
* contas poupança;
* carteiras;
* investimentos.

---

## Critérios de Aceite

O participante deverá conseguir:

* criar conta financeira;
* editar conta financeira;
* desativar conta financeira;
* visualizar saldo atual da conta.

---

## Campos Obrigatórios

| Campo         | Tipo      |
| ------------- | --------- |
| Nome          | Texto     |
| Tipo          | Enum      |
| Saldo Inicial | Monetário |

---

## Tipos de Conta

* Conta Corrente
* Poupança
* Carteira
* Investimento

---

## Alterações Necessárias

### Cadastro de Movimentações

O cadastro de movimentações existente deverá ser alterado para exigir a seleção de uma conta financeira.

### Dashboard Financeiro

O dashboard deverá considerar o saldo consolidado das contas financeiras cadastradas.

---

# RN008 — Vínculo Obrigatório de Movimentação

Toda movimentação financeira deverá estar vinculada a uma conta financeira.

Não será permitido registrar movimentações sem uma conta associada.

---

# RN009 — Cálculo de Saldo por Conta

O saldo de cada conta deverá ser calculado automaticamente com base em:

* saldo inicial;
* receitas;
* despesas;
* pagamentos de faturas.

---

# RF021 — Cofrinhos (Metas Financeiras)

## Tipo

Nova funcionalidade.

## Descrição

O sistema deverá permitir a criação de cofrinhos financeiros destinados ao acompanhamento de objetivos financeiros.

Os cofrinhos representam reservas financeiras destinadas a uma finalidade específica.

---

## Exemplos

* Reserva de Emergência
* Viagem
* Casa Própria
* Veículo

---

## Critérios de Aceite

O participante deverá conseguir:

* criar cofrinho;
* editar cofrinho;
* pausar cofrinho;
* concluir cofrinho;
* visualizar evolução do objetivo.

---

## Campos Obrigatórios

| Campo      | Tipo      |
| ---------- | --------- |
| Nome       | Texto     |
| Valor Alvo | Monetário |

---

## Campos Opcionais

| Campo         | Tipo  |
| ------------- | ----- |
| Data Prevista | Data  |
| Descrição     | Texto |

---

# RF022 — Aportes em Cofrinhos

## Tipo

Nova funcionalidade.

## Descrição

O sistema deverá permitir registrar aportes financeiros em um cofrinho.

Cada aporte representará uma contribuição para o alcance da meta financeira.

---

## Critérios de Aceite

O participante deverá conseguir:

* registrar aporte;
* editar aporte;
* remover aporte.

---

## Campos Obrigatórios

| Campo    | Tipo       |
| -------- | ---------- |
| Cofrinho | Referência |
| Valor    | Monetário  |
| Data     | Data       |

---

# RN010 — Cálculo de Progresso da Meta

O valor acumulado do cofrinho deverá ser calculado automaticamente através da soma dos aportes realizados.

Não deverá existir campo editável para armazenamento do valor atual da meta.

---

# RN011 — Percentual de Conclusão

O sistema deverá calcular automaticamente o percentual de progresso do cofrinho.

Exemplo:

```text
Meta: R$ 10.000

Aportes: R$ 4.000

Progresso: 40%
```

---

# RF023 — Orçamentos Mensais

## Tipo

Nova funcionalidade.

## Descrição

O sistema deverá permitir definir limites de gastos para categorias financeiras em períodos específicos.

---

## Critérios de Aceite

O participante deverá conseguir:

* criar orçamento;
* editar orçamento;
* remover orçamento;
* acompanhar percentual consumido.

---

## Campos Obrigatórios

| Campo        | Tipo       |
| ------------ | ---------- |
| Categoria    | Referência |
| Valor Limite | Monetário  |
| Competência  | Mês/Ano    |

---

# RN012 — Consumo de Orçamento

O sistema deverá calcular automaticamente o valor consumido do orçamento com base nas despesas realizadas na categoria vinculada.

---

# RN013 — Alertas de Limite

O sistema deverá gerar alertas automáticos quando:

* atingir 80% do orçamento;
* atingir 100% do orçamento;
* ultrapassar o orçamento.

Os percentuais deverão ser configuráveis futuramente.

---

# RF024 — Automatização do Pagamento de Faturas

## Tipo

Evolução de funcionalidade existente.

## Descrição

O sistema deverá ampliar o controle atual de cartões de crédito e faturas, permitindo a automatização do pagamento das faturas.

---

## Alterações Necessárias

### Cadastro de Cartão

O cadastro de cartão existente deverá ser alterado para incluir:

| Campo                | Tipo             |
| -------------------- | ---------------- |
| Pagamento Automático | Booleano         |
| Conta de Pagamento   | Conta Financeira |

---

## Regras

Por padrão:

```text
Pagamento Automático = Sim
```

Ao cadastrar um cartão novo.

---

## Critérios de Aceite

Quando uma fatura atingir sua data de vencimento:

### Cenário 1

Pagamento Automático = Sim

O sistema deverá:

* marcar a fatura como paga;
* gerar movimentação de saída;
* vincular a movimentação à conta configurada;
* atualizar o saldo da conta.

---

### Cenário 2

Pagamento Automático = Não

O sistema deverá:

* manter a fatura pendente;
* aguardar ação manual do usuário.

---

# RN014 — Geração de Obrigações Financeiras

Compras parceladas já existentes deverão continuar gerando parcelas futuras e vinculando-as às respectivas faturas.

A implementação desta funcionalidade não deverá alterar o comportamento atual de parcelamento.

---

# RN015 — Integridade Financeira

Após qualquer alteração em:

* movimentações;
* aportes;
* orçamentos;
* faturas;
* pagamentos automáticos;

o sistema deverá recalcular automaticamente:

* saldo das contas;
* progresso dos cofrinhos;
* indicadores financeiros;
* consumo dos orçamentos.

---

# Impacto Técnico Esperado

As seguintes funcionalidades existentes deverão ser revisadas:

| Funcionalidade Atual    | Alteração Necessária                     |
| ----------------------- | ---------------------------------------- |
| Movimentações           | Inclusão obrigatória de conta financeira |
| Cartões                 | Inclusão de conta de pagamento           |
| Faturas                 | Automatização do pagamento               |
| Dashboard               | Consolidação por contas                  |
| Indicadores Financeiros | Inclusão de metas e orçamentos           |
| Cálculo de Saldo        | Passará a utilizar contas financeiras    |

Esse conjunto forma um escopo coerente e implementável, sem introduzir ainda a complexidade de recorrências, transferências entre contas ou projeções financeiras avançadas.
