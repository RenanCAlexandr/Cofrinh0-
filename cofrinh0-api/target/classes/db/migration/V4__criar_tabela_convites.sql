CREATE SEQUENCE seq_convites START WITH 1 INCREMENT BY 1;

CREATE TABLE convites (
    id BIGINT NOT NULL DEFAULT nextval('seq_convites'),
    i_espacos_financeiros BIGINT NOT NULL,
    email_convidado VARCHAR(200) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDENTE',
    aud_criado_por VARCHAR(16) NULL,
    aud_dh_criacao TIMESTAMP(6) NULL,
    aud_versao INTEGER NULL,
    aud_dh_alteracao TIMESTAMP(6) NULL,
    aud_alterado_por VARCHAR(16) NULL,
    CONSTRAINT pk_convites PRIMARY KEY (id),
    CONSTRAINT fk_convites_espacos FOREIGN KEY (i_espacos_financeiros) REFERENCES espacos_financeiros (id)
);

CREATE INDEX idx_convites_espacos ON convites (i_espacos_financeiros);
CREATE INDEX idx_convites_email ON convites (email_convidado);
