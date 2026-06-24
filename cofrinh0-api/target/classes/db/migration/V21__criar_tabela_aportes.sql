-- V21__criar_tabela_aportes.sql
-- Criar tabela de Aportes (depósitos/contribuições para cofrinhos)
-- 
-- Estrutura:
-- - i_cofrinhos FK: vincula aporte ao cofrinho
-- - i_usuarios FK: quem fez o aporte
-- - valor: valor depositado
-- - data_aporte: quando foi feito o aporte
-- - ativo: soft delete

CREATE TABLE aportes (
    id BIGSERIAL PRIMARY KEY,
    i_cofrinhos BIGINT NOT NULL,
    valor NUMERIC(15,2) NOT NULL,
    data_aporte DATE NOT NULL,
    i_usuarios BIGINT,
    descricao VARCHAR(500),
    dt_criacao TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    ativo BOOLEAN NOT NULL DEFAULT TRUE,
    
    CONSTRAINT fk_aportes_cofrinho 
        FOREIGN KEY (i_cofrinhos) 
        REFERENCES cofrinhos(id) ON DELETE RESTRICT,
    
    CONSTRAINT fk_aportes_usuario 
        FOREIGN KEY (i_usuarios) 
        REFERENCES usuarios(id) ON DELETE SET NULL
);

-- Índices para otimizar queries
CREATE INDEX idx_aportes_cofrinho ON aportes(i_cofrinhos);
CREATE INDEX idx_aportes_usuario ON aportes(i_usuarios);
CREATE INDEX idx_aportes_data ON aportes(data_aporte);
CREATE INDEX idx_aportes_cofrinho_ativo ON aportes(i_cofrinhos, ativo);

-- Validações de constraint
ALTER TABLE aportes 
    ADD CONSTRAINT ck_aportes_valor CHECK (valor > 0),
    ADD CONSTRAINT ck_aportes_data CHECK (data_aporte <= CURRENT_DATE);

-- Comentários
COMMENT ON TABLE aportes IS 'Representa depósitos/contribuições para um cofrinho (meta informativa)';
COMMENT ON COLUMN aportes.valor IS 'Valor do aporte em reais, sempre positivo';
COMMENT ON COLUMN aportes.data_aporte IS 'Data do aporte, não pode ser no futuro';
