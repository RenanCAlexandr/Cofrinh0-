-- FASE 0: Migração Step 1/4 - Adicionar coluna NULLABLE para contas
-- Permite dados existentes continuarem sem conta

ALTER TABLE movimentacoes
ADD COLUMN i_contas_financeiras BIGINT NULL;

-- Foreign key será adicionada em V16 após validação
-- CREATE INDEX idx_movimentacoes_contas ON movimentacoes (i_contas_financeiras);
