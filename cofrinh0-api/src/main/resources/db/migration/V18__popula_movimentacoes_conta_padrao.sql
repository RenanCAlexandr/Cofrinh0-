-- V18: Popula movimentações existentes com conta padrão (Fase 2 - Integração)
-- Motivo: Cada movimentação deve ter uma conta

BEGIN;

-- Verificar se existem movimentações sem conta
DO $$
DECLARE
    count_orphan INTEGER;
BEGIN
    SELECT COUNT(*) INTO count_orphan
    FROM movimentacoes m
    WHERE m.i_contas_financeiras IS NULL;
    
    IF count_orphan > 0 THEN
        RAISE NOTICE 'Populando % movimentações orfãs com conta padrão', count_orphan;
    END IF;
END $$;

-- Popular movimentações com conta padrão do espaço
UPDATE movimentacoes m
SET i_contas_financeiras = (
    SELECT cf.id
    FROM contas_financeiras cf
    WHERE cf.i_espacos_financeiros = m.i_espacos_financeiros
    AND cf.nome = 'Padrão'
    AND cf.ativo = true
    LIMIT 1
)
WHERE m.i_contas_financeiras IS NULL
AND EXISTS (
    SELECT 1
    FROM contas_financeiras cf
    WHERE cf.i_espacos_financeiros = m.i_espacos_financeiros
    AND cf.nome = 'Padrão'
);

-- Validar resultado
DO $$
DECLARE
    still_orphan INTEGER;
BEGIN
    SELECT COUNT(*) INTO still_orphan
    FROM movimentacoes m
    WHERE m.i_contas_financeiras IS NULL;
    
    IF still_orphan > 0 THEN
        RAISE EXCEPTION 'ERRO: Ainda existem % movimentações sem conta. Verifique se contas padrão foram criadas.', still_orphan;
    END IF;
    
    RAISE NOTICE 'SUCCESS: Todas as movimentações foram populadas com conta padrão';
END $$;

COMMIT;
