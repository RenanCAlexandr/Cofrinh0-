-- FASE 0: Preparação - Criar tabela de Contas Financeiras
-- Pré-requisito para movimento financeiro vinculado a contas

CREATE SEQUENCE seq_contas_financeiras START WITH 1 INCREMENT BY 1;

CREATE TABLE contas_financeiras (
    id BIGINT NOT NULL DEFAULT nextval('seq_contas_financeiras'),
    i_espacos_financeiros BIGINT NOT NULL,
    nome VARCHAR(100) NOT NULL,
    tipo VARCHAR(50) NOT NULL,  -- CORRENTE, POUPANCA, CARTEIRA, etc
    saldo_inicial NUMERIC(15, 2) NOT NULL DEFAULT 0.00,
    ativo BOOLEAN NOT NULL DEFAULT TRUE,
    aud_criado_por VARCHAR(16) NULL,
    aud_dh_criacao TIMESTAMP(6) NULL,
    aud_versao INTEGER NULL,
    aud_dh_alteracao TIMESTAMP(6) NULL,
    aud_alterado_por VARCHAR(16) NULL,
    CONSTRAINT pk_contas_financeiras PRIMARY KEY (id),
    CONSTRAINT fk_contas_espacos FOREIGN KEY (i_espacos_financeiros) REFERENCES espacos_financeiros (id),
    CONSTRAINT uq_contas_nome_por_espaco UNIQUE (i_espacos_financeiros, nome)
);

CREATE INDEX idx_contas_espacos ON contas_financeiras (i_espacos_financeiros);
CREATE INDEX idx_contas_ativo ON contas_financeiras (ativo);

-- Constraint para validar tipo
ALTER TABLE contas_financeiras
ADD CONSTRAINT ck_contas_tipo CHECK (tipo IN ('CORRENTE', 'POUPANCA', 'CARTEIRA', 'INVESTIMENTO', 'CREDITO'));
