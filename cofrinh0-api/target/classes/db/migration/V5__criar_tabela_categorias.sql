CREATE SEQUENCE seq_categorias START WITH 1 INCREMENT BY 1;

CREATE TABLE categorias (
    id BIGINT NOT NULL DEFAULT nextval('seq_categorias'),
    i_espacos_financeiros BIGINT NOT NULL,
    nome VARCHAR(100) NOT NULL,
    ativo BOOLEAN NOT NULL DEFAULT TRUE,
    aud_criado_por VARCHAR(16) NULL,
    aud_dh_criacao TIMESTAMP(6) NULL,
    aud_versao INTEGER NULL,
    aud_dh_alteracao TIMESTAMP(6) NULL,
    aud_alterado_por VARCHAR(16) NULL,
    CONSTRAINT pk_categorias PRIMARY KEY (id),
    CONSTRAINT fk_categorias_espacos FOREIGN KEY (i_espacos_financeiros) REFERENCES espacos_financeiros (id)
);

CREATE INDEX idx_categorias_espacos ON categorias (i_espacos_financeiros);
