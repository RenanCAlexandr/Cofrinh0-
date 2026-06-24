-- V19: Validar e tornar i_contas_financeiras NOT NULL (Fase 2 - Integração)
-- Motivo: Após popular com conta padrão, garantir que toda movimentação tenha uma conta

BEGIN;

-- Validar integridade referencial antes de tornar NOT NULL
DO $$
DECLARE
    orphan_count INTEGER;
BEGIN
    SELECT COUNT(*) INTO orphan_count
    FROM movimentacoes m
    WHERE m.i_contas_financeiras IS NULL;
    
    IF orphan_count > 0 THEN
        RAISE EXCEPTION 'VALIDAÇÃO FALHOU: % movimentações ainda sem conta. Migration V18 pode ter falhado.', orphan_count;
    END IF;
    
    RAISE NOTICE 'VALIDAÇÃO OK: Todas as movimentações têm conta atribuída';
END $$;

-- Tornar coluna NOT NULL (idempotente)
DO $$ BEGIN
    IF NOT EXISTS (
        SELECT 1 FROM information_schema.columns 
        WHERE table_name = 'movimentacoes' 
        AND column_name = 'i_contas_financeiras'
        AND is_nullable = 'NO'
    ) THEN
        ALTER TABLE movimentacoes
        ALTER COLUMN i_contas_financeiras SET NOT NULL;
    END IF;
END $$;

COMMIT;
