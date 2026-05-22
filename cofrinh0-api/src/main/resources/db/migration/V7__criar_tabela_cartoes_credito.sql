CREATE SEQUENCE seq_cartoes_credito START WITH 1 INCREMENT BY 1;

CREATE TABLE cartoes_credito (
    id BIGINT NOT NULL DEFAULT nextval('seq_cartoes_credito'),
    i_espacos_financeiros BIGINT NOT NULL,
    nome VARCHAR(100) NOT NULL,
    limite NUMERIC(15, 2) NOT NULL,
    dia_vencimento INTEGER NOT NULL,
    dia_fechamento INTEGER NOT NULL,
    aud_criado_por VARCHAR(16) NULL,
    aud_dh_criacao TIMESTAMP(6) NULL,
    aud_versao INTEGER NULL,
    aud_dh_alteracao TIMESTAMP(6) NULL,
    aud_alterado_por VARCHAR(16) NULL,
    CONSTRAINT pk_cartoes_credito PRIMARY KEY (id),
    CONSTRAINT fk_cartoes_credito_espacos FOREIGN KEY (i_espacos_financeiros) REFERENCES espacos_financeiros (id)
);

CREATE INDEX idx_cartoes_credito_espacos ON cartoes_credito (i_espacos_financeiros);
