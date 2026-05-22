CREATE SEQUENCE seq_espacos_financeiros START WITH 1 INCREMENT BY 1;

CREATE TABLE espacos_financeiros (
    id BIGINT NOT NULL DEFAULT nextval('seq_espacos_financeiros'),
    nome VARCHAR(100) NOT NULL,
    i_usuarios_criador BIGINT NOT NULL,
    aud_criado_por VARCHAR(16) NULL,
    aud_dh_criacao TIMESTAMP(6) NULL,
    aud_versao INTEGER NULL,
    aud_dh_alteracao TIMESTAMP(6) NULL,
    aud_alterado_por VARCHAR(16) NULL,
    CONSTRAINT pk_espacos_financeiros PRIMARY KEY (id),
    CONSTRAINT fk_espacos_financeiros_criador FOREIGN KEY (i_usuarios_criador) REFERENCES usuarios (id)
);

CREATE INDEX idx_espacos_financeiros_criador ON espacos_financeiros (i_usuarios_criador);
