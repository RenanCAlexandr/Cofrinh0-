CREATE SEQUENCE seq_compras_cartao START WITH 1 INCREMENT BY 1;

CREATE TABLE compras_cartao (
    id BIGINT NOT NULL DEFAULT nextval('seq_compras_cartao'),
    i_cartoes_credito BIGINT NOT NULL,
    i_categorias BIGINT NOT NULL,
    i_usuarios BIGINT NOT NULL,
    valor_total NUMERIC(15, 2) NOT NULL,
    quantidade_parcelas INTEGER NOT NULL,
    descricao VARCHAR(500) NULL,
    dt_compra DATE NOT NULL,
    aud_criado_por VARCHAR(16) NULL,
    aud_dh_criacao TIMESTAMP(6) NULL,
    aud_versao INTEGER NULL,
    aud_dh_alteracao TIMESTAMP(6) NULL,
    aud_alterado_por VARCHAR(16) NULL,
    CONSTRAINT pk_compras_cartao PRIMARY KEY (id),
    CONSTRAINT fk_compras_cartao_cartoes FOREIGN KEY (i_cartoes_credito) REFERENCES cartoes_credito (id),
    CONSTRAINT fk_compras_cartao_categorias FOREIGN KEY (i_categorias) REFERENCES categorias (id),
    CONSTRAINT fk_compras_cartao_usuarios FOREIGN KEY (i_usuarios) REFERENCES usuarios (id)
);

CREATE INDEX idx_compras_cartao_cartoes ON compras_cartao (i_cartoes_credito);
CREATE INDEX idx_compras_cartao_categorias ON compras_cartao (i_categorias);
CREATE INDEX idx_compras_cartao_usuarios ON compras_cartao (i_usuarios);
