-- V22__criar_indices_cofrinhos_aportes.sql
-- Criar índices adicionais e garantir performance
--
-- Esta migration otimiza queries frequentes:
-- - Listar cofrinhos por espaço
-- - Calcular saldo de cofrinho (SUM aportes)
-- - Validar integridade referencial

-- Índice composto para listar cofrinhos ativos de um espaço
CREATE INDEX IF NOT EXISTS idx_cofrinhos_espaco_ativo_nome 
    ON cofrinhos(i_espacos_financeiros, ativo, nome);

-- Índice para achar aporte por cofrinho (para cálculo de saldo)
CREATE INDEX IF NOT EXISTS idx_aportes_cofrinho_ativo_valor 
    ON aportes(i_cofrinhos, ativo, valor);

-- Índice para validar existência rápida
CREATE INDEX IF NOT EXISTS idx_aportes_cofrinho_ativo 
    ON aportes(i_cofrinhos, ativo);

-- Índice para listar aportes de um cofrinho ordenado por data
CREATE INDEX IF NOT EXISTS idx_aportes_cofrinho_data_desc 
    ON aportes(i_cofrinhos, data_aporte DESC) WHERE ativo = true;

-- Validação: não permitir cofrinho duplicado (mesmo nome no mesmo espaço)
ALTER TABLE cofrinhos 
    ADD CONSTRAINT uq_cofrinho_espaco_nome 
    UNIQUE (i_espacos_financeiros, nome, ativo);

-- Comentário
COMMENT ON TABLE cofrinhos IS 'Performance: índices criados para queries de listagem e cálculo de saldo';
