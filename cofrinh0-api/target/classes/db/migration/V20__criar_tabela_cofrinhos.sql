-- V20__criar_tabela_cofrinhos.sql
-- Criar tabela de Cofrinhos (metas informativas)
-- 
-- Estrutura:
-- - i_espacos_financeiros FK: vincula cofrinho ao espaço
-- - valor_alvo: meta em reais
-- - data_prevista: quando espera alcançar a meta
-- - status: ATIVO, ALCANCADO, CANCELADO
-- - ativo: soft delete (true = ativo, false = excluído)

CREATE TABLE cofrinhos (
    id BIGSERIAL PRIMARY KEY,
    i_espacos_financeiros BIGINT NOT NULL,
    nome VARCHAR(100) NOT NULL,
    descricao VARCHAR(500),
    valor_alvo NUMERIC(15,2) NOT NULL,
    data_prevista DATE,
    status VARCHAR(20) NOT NULL DEFAULT 'ATIVO',
    dt_criacao TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    dt_ultima_atualizacao TIMESTAMP,
    ativo BOOLEAN NOT NULL DEFAULT TRUE,
    
    CONSTRAINT fk_cofrinhos_espaco 
        FOREIGN KEY (i_espacos_financeiros) 
        REFERENCES espacos_financeiros(id) ON DELETE RESTRICT
);

-- Índices para otimizar queries
CREATE INDEX idx_cofrinhos_espaco ON cofrinhos(i_espacos_financeiros);
CREATE INDEX idx_cofrinhos_ativo ON cofrinhos(ativo);
CREATE INDEX idx_cofrinhos_espaco_ativo ON cofrinhos(i_espacos_financeiros, ativo);

-- Validações de constraint
ALTER TABLE cofrinhos 
    ADD CONSTRAINT ck_cofrinhos_valor_alvo CHECK (valor_alvo > 0),
    ADD CONSTRAINT ck_cofrinhos_status CHECK (status IN ('ATIVO', 'ALCANCADO', 'CANCELADO'));

-- Comentários
COMMENT ON TABLE cofrinhos IS 'Representa metas financeiras informativas (não debitam automaticamente)';
