CREATE SEQUENCE seq_participantes START WITH 1 INCREMENT BY 1;

CREATE TABLE participantes (
    id BIGINT NOT NULL DEFAULT nextval('seq_participantes'),
    i_usuarios BIGINT NOT NULL,
    i_espacos_financeiros BIGINT NOT NULL,
    papel VARCHAR(20) NOT NULL DEFAULT 'MEMBRO',
    aud_criado_por VARCHAR(16) NULL,
    aud_dh_criacao TIMESTAMP(6) NULL,
    aud_versao INTEGER NULL,
    aud_dh_alteracao TIMESTAMP(6) NULL,
    aud_alterado_por VARCHAR(16) NULL,
    CONSTRAINT pk_participantes PRIMARY KEY (id),
    CONSTRAINT fk_participantes_usuarios FOREIGN KEY (i_usuarios) REFERENCES usuarios (id),
    CONSTRAINT fk_participantes_espacos FOREIGN KEY (i_espacos_financeiros) REFERENCES espacos_financeiros (id),
    CONSTRAINT uk_participantes_usuario_espaco UNIQUE (i_usuarios, i_espacos_financeiros)
);

CREATE INDEX idx_participantes_usuarios ON participantes (i_usuarios);
CREATE INDEX idx_participantes_espacos ON participantes (i_espacos_financeiros);
