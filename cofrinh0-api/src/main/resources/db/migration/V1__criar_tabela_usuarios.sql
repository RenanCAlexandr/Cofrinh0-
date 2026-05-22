CREATE SEQUENCE seq_usuarios START WITH 1 INCREMENT BY 1;

CREATE TABLE usuarios (
    id BIGINT NOT NULL DEFAULT nextval('seq_usuarios'),
    nome VARCHAR(150) NOT NULL,
    email VARCHAR(200) NOT NULL,
    senha VARCHAR(255) NOT NULL,
    aud_criado_por VARCHAR(16) NULL,
    aud_dh_criacao TIMESTAMP(6) NULL,
    aud_versao INTEGER NULL,
    aud_dh_alteracao TIMESTAMP(6) NULL,
    aud_alterado_por VARCHAR(16) NULL,
    CONSTRAINT pk_usuarios PRIMARY KEY (id),
    CONSTRAINT uk_usuarios_email UNIQUE (email)
);

CREATE INDEX idx_usuarios_email ON usuarios (email);
