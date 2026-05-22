# Documento de Requisitos — Sistema Web de Organização Financeira Compartilhada

# 1. Visão Geral do Produto

## Objetivo

O sistema deverá permitir que usuários realizem o controle financeiro pessoal ou compartilhado através de um ambiente centralizado denominado Espaço Financeiro.

O produto deverá substituir controles financeiros realizados em:

* planilhas;
* anotações;
* aplicativos desconectados.

O sistema deverá auxiliar usuários a:

* registrar receitas e despesas;
* acompanhar gastos;
* visualizar hábitos financeiros;
* controlar cartões de crédito;
* analisar evolução financeira.

---

# 2. Escopo do Produto

O sistema deverá atender:

* usuários individuais;
* casais;
* usuários que desejam compartilhar um mesmo ambiente financeiro.

O principal diferencial do produto será:

```text id="u3rlkg"
controle financeiro colaborativo
```

---

# 3. Personas

## Persona 1 — Usuário Individual

Como usuário individual, quero controlar minhas receitas e despesas em um único lugar, para que eu consiga entender minha situação financeira mensal.

---

## Persona 2 — Casal

Como participante de um Espaço Financeiro compartilhado, quero visualizar os gastos do casal, para que possamos tomar decisões financeiras juntos.

---

# 4. Requisitos Funcionais

# RF001 — Cadastro de Usuário

## Descrição

O sistema deverá permitir que usuários realizem cadastro individual.

---

## Critérios de aceite

* O usuário deverá informar:

  * nome;
  * e-mail;
  * senha.
* O sistema não deverá permitir e-mails duplicados.
* O sistema deverá permitir autenticação após cadastro concluído.

---

# RF002 — Autenticação

## Descrição

O sistema deverá permitir autenticação de usuários cadastrados.

---

## Critérios de aceite

* O usuário deverá informar:

  * e-mail;
  * senha.
* O sistema deverá validar credenciais.
* O sistema deverá impedir autenticação com dados inválidos.

---

# RF003 — Criação de Espaço Financeiro

## História de Usuário

Como usuário autenticado, quero criar um Espaço Financeiro, para que eu consiga organizar minhas finanças.

---

## Critérios de aceite

* O usuário deverá informar o nome do Espaço Financeiro.
* O sistema deverá vincular automaticamente o criador ao espaço criado.
* O sistema deverá permitir espaços:

  * individuais;
  * compartilhados.

---

# RF004 — Convite de Participantes

## História de Usuário

Como participante de um Espaço Financeiro, quero convidar outro usuário, para que ele participe do controle financeiro compartilhado.

---

## Critérios de aceite

* O sistema deverá permitir envio de convite por e-mail.
* O usuário convidado deverá aceitar o convite.
* O sistema deverá vincular o participante ao Espaço Financeiro após aceite.

---

# RF005 — Cadastro de Movimentações

## História de Usuário

Como participante de um Espaço Financeiro, quero registrar movimentações financeiras, para que eu consiga acompanhar receitas e despesas.

---

## Critérios de aceite

* O sistema deverá permitir cadastro de:

  * entradas;
  * saídas.
* O sistema deverá exigir:

  * valor;
  * categoria;
  * data;
  * tipo da movimentação.
* O sistema deverá permitir descrição opcional.
* O sistema deverá registrar o responsável pela movimentação.

---

# RF006 — Listagem de Movimentações

## Descrição

O sistema deverá permitir visualização das movimentações financeiras cadastradas.

---

## Critérios de aceite

* O sistema deverá apresentar:

  * descrição;
  * categoria;
  * valor;
  * data;
  * responsável.
* O sistema deverá permitir ordenação por data.
* O sistema deverá permitir paginação da listagem.

---

# RF007 — Filtros de Movimentações

## História de Usuário

Como participante do Espaço Financeiro, quero filtrar movimentações, para que eu consiga localizar informações específicas.

---

## Critérios de aceite

O sistema deverá permitir filtros por:

* período;
* categoria;
* participante;
* tipo;
* valor.

---

# RF008 — Cadastro de Categorias

## Descrição

O sistema deverá permitir gerenciamento de categorias financeiras.

---

## Critérios de aceite

O usuário deverá conseguir:

* criar categoria;
* editar categoria;
* desativar categoria.

---

# RF009 — Cadastro de Cartões de Crédito

## História de Usuário

Como participante do Espaço Financeiro, quero cadastrar cartões de crédito, para que eu consiga controlar gastos parcelados e faturas.

---

## Critérios de aceite

O sistema deverá permitir cadastro de:

* nome do cartão;
* limite;
* vencimento;
* data de fechamento.

---

# RF010 — Cadastro de Compras no Cartão

## Descrição

O sistema deverá permitir registrar compras realizadas no cartão de crédito.

---

## Critérios de aceite

* O sistema deverá permitir informar:

  * valor;
  * categoria;
  * cartão;
  * quantidade de parcelas.
* O sistema deverá gerar automaticamente parcelas futuras.
* O sistema deverá associar parcelas à fatura correspondente.

---

# RF011 — Visualização de Faturas

## Descrição

O sistema deverá permitir visualização das faturas dos cartões cadastrados.

---

## Critérios de aceite

A fatura deverá apresentar:

* valor total;
* vencimento;
* lista de compras;
* parcelas vinculadas.

---

# RF012 — Dashboard Financeiro

## História de Usuário

Como participante do Espaço Financeiro, quero visualizar indicadores financeiros, para que eu consiga entender minha situação financeira atual.

---

## Critérios de aceite

O dashboard deverá apresentar:

* receitas do mês;
* despesas do mês;
* saldo atual;
* economia do mês.

---

# RF013 — Gráfico de Gastos por Categoria

## Descrição

O sistema deverá apresentar distribuição de gastos por categoria.

---

## Critérios de aceite

* O gráfico deverá considerar o período selecionado.
* O gráfico deverá exibir percentual por categoria.

---

# RF014 — Evolução Financeira Mensal

## Descrição

O sistema deverá apresentar comparativo financeiro mensal.

---

## Critérios de aceite

O sistema deverá apresentar:

* receitas;
* despesas;
* saldo.

Por período mensal.

---

# RF015 — Geração de Insights Financeiros

## História de Usuário

Como participante do Espaço Financeiro, quero receber análises automáticas dos meus hábitos financeiros, para que eu consiga melhorar meu controle financeiro.

---

## Critérios de aceite

O sistema deverá gerar mensagens relacionadas a:

* aumento de gastos;
* redução de economia;
* crescimento de categorias específicas.

---

# RF016 — Gerenciamento de Participantes

## Descrição

O sistema deverá permitir gerenciamento dos participantes do Espaço Financeiro.

---

## Critérios de aceite

O sistema deverá permitir:

* visualizar participantes;
* remover participantes;
* reenviar convites pendentes.

---

# 5. Regras de Negócio

# RN001 — Isolamento de Espaço Financeiro

Movimentações, cartões e categorias deverão pertencer exclusivamente ao Espaço Financeiro correspondente.

---

# RN002 — Compartilhamento de Dados

Todos os participantes do Espaço Financeiro deverão visualizar os mesmos dados financeiros do espaço compartilhado.

---

# RN003 — Histórico Financeiro

O sistema não deverá remover movimentações financeiras permanentemente sem confirmação explícita do usuário.

---

# RN004 — Parcelamentos

Compras parceladas deverão impactar automaticamente os meses futuros.

---

# RN005 — Responsável da Movimentação

Toda movimentação deverá possuir um responsável associado.

---

# RN006 — Participante Único

O sistema deverá permitir utilização individual sem obrigatoriedade de compartilhamento.

---

# RN007 — Integridade Financeira

O sistema deverá recalcular automaticamente:

* saldos;
* totais;
* faturas;
* indicadores.

Após alterações financeiras.

---

# 6. Requisitos Não Funcionais

# RNF001 — Tempo de Resposta

O sistema deverá carregar páginas principais em até 3 segundos considerando conexão estável.

---

# RNF002 — Responsividade

O sistema deverá permitir utilização em:

* desktops;
* tablets;
* dispositivos móveis.

---

# RNF003 — Segurança

O sistema deverá exigir autenticação para acesso às informações financeiras.

---

# RNF004 — Isolamento de Dados

Usuários não participantes de um Espaço Financeiro não deverão acessar dados de outros espaços.

---

# RNF005 — Disponibilidade

O sistema deverá manter disponibilidade contínua para operações de consulta e cadastro financeiro.

---

# RNF006 — Usabilidade

O cadastro de movimentações deverá ser executado em fluxo reduzido, contendo no máximo:

* uma tela;
* um formulário principal.

---

# 7. Premissas

* O sistema será inicialmente um sistema web.
* O sistema permitirá expansão futura para aplicativos móveis.
* O sistema inicialmente suportará moeda única por Espaço Financeiro.

---

# 8. Restrições

* O sistema não realizará integração bancária na primeira versão.
* O sistema não realizará pagamentos.
* O sistema não substituirá sistemas bancários.

---

# 9. Objetivo de Experiência do Produto

O sistema deverá transmitir:

* simplicidade;
* organização;
* clareza;
* colaboração financeira;
* sensação de controle financeiro saudável.
