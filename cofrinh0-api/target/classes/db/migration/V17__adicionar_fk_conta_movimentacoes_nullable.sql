-- V17: Adicionar coluna i_contas_financeiras como NULLABLE (Fase 2 - Integração)
-- Motivo: Popular com conta padrão antes de tornar obrigatória

DO $$ BEGIN
    IF NOT EXISTS (
        SELECT 1 FROM information_schema.columns 
        WHERE table_name = 'movimentacoes' AND column_name = 'i_contas_financeiras'
    ) THEN
        ALTER TABLE movimentacoes
        ADD COLUMN i_contas_financeiras BIGINT NULL;
    END IF;
END $$;

-- Criar índice para queries futuras (ignora se já existe)
DO $$ BEGIN
    IF NOT EXISTS (
        SELECT 1 FROM pg_indexes
        WHERE tablename = 'movimentacoes' AND indexname = 'idx_movimentacoes_conta_financeira'
    ) THEN
        CREATE INDEX idx_movimentacoes_conta_financeira 
        ON movimentacoes(i_contas_financeiras);
    END IF;
END $$;

-- Criar constraint FK (sem validação por enquanto)
DO $$ BEGIN
    IF NOT EXISTS (
        SELECT 1 FROM information_schema.table_constraints 
        WHERE table_name = 'movimentacoes' AND constraint_name = 'fk_movimentacoes_conta_financeira'
    ) THEN
        ALTER TABLE movimentacoes
        ADD CONSTRAINT fk_movimentacoes_conta_financeira 
        FOREIGN KEY (i_contas_financeiras) 
        REFERENCES contas_financeiras(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE;
    END IF;
END $$;
