CREATE SEQUENCE seq_parcelas START WITH 1 INCREMENT BY 1;

CREATE TABLE parcelas (
    id BIGINT NOT NULL DEFAULT nextval('seq_parcelas'),
    i_compras_cartao BIGINT NOT NULL,
    numero_parcela INTEGER NOT NULL,
    valor NUMERIC(15, 2) NOT NULL,
    dt_vencimento DATE NOT NULL,
    aud_criado_por VARCHAR(16) NULL,
    aud_dh_criacao TIMESTAMP(6) NULL,
    aud_versao INTEGER NULL,
    aud_dh_alteracao TIMESTAMP(6) NULL,
    aud_alterado_por VARCHAR(16) NULL,
    CONSTRAINT pk_parcelas PRIMARY KEY (id),
    CONSTRAINT fk_parcelas_compras FOREIGN KEY (i_compras_cartao) REFERENCES compras_cartao (id)
);

CREATE INDEX idx_parcelas_compras ON parcelas (i_compras_cartao);
CREATE INDEX idx_parcelas_dt_vencimento ON parcelas (dt_vencimento);
