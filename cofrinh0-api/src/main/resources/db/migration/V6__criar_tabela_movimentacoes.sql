CREATE SEQUENCE seq_movimentacoes START WITH 1 INCREMENT BY 1;

CREATE TABLE movimentacoes (
    id BIGINT NOT NULL DEFAULT nextval('seq_movimentacoes'),
    i_espacos_financeiros BIGINT NOT NULL,
    i_categorias BIGINT NOT NULL,
    i_usuarios BIGINT NOT NULL,
    valor NUMERIC(15, 2) NOT NULL,
    tipo VARCHAR(10) NOT NULL,
    dt_movimentacao DATE NOT NULL,
    descricao VARCHAR(500) NULL,
    aud_criado_por VARCHAR(16) NULL,
    aud_dh_criacao TIMESTAMP(6) NULL,
    aud_versao INTEGER NULL,
    aud_dh_alteracao TIMESTAMP(6) NULL,
    aud_alterado_por VARCHAR(16) NULL,
    CONSTRAINT pk_movimentacoes PRIMARY KEY (id),
    CONSTRAINT fk_movimentacoes_espacos FOREIGN KEY (i_espacos_financeiros) REFERENCES espacos_financeiros (id),
    CONSTRAINT fk_movimentacoes_categorias FOREIGN KEY (i_categorias) REFERENCES categorias (id),
    CONSTRAINT fk_movimentacoes_usuarios FOREIGN KEY (i_usuarios) REFERENCES usuarios (id),
    CONSTRAINT ck_movimentacoes_tipo CHECK (tipo IN ('ENTRADA', 'SAIDA'))
);

CREATE INDEX idx_movimentacoes_espacos ON movimentacoes (i_espacos_financeiros);
CREATE INDEX idx_movimentacoes_categorias ON movimentacoes (i_categorias);
CREATE INDEX idx_movimentacoes_usuarios ON movimentacoes (i_usuarios);
CREATE INDEX idx_movimentacoes_dt ON movimentacoes (dt_movimentacao);
