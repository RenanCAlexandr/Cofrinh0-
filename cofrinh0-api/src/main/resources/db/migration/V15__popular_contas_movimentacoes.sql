-- FASE 0: Migração Step 3/4 - Popular movimentações com conta "Padrão"
-- Vincula todas as movimentações existentes à conta padrão do seu espaço

UPDATE movimentacoes m
SET i_contas_financeiras = (
    SELECT cf.id
    FROM contas_financeiras cf
    WHERE cf.i_espacos_financeiros = m.i_espacos_financeiros
    AND cf.nome = 'Padrão'
    LIMIT 1
)
WHERE m.i_contas_financeiras IS NULL
AND EXISTS (
    SELECT 1
    FROM contas_financeiras cf
    WHERE cf.i_espacos_financeiros = m.i_espacos_financeiros
    AND cf.nome = 'Padrão'
);

-- Verificar resultado
SELECT 
    'Movimentações populadas' as info,
    COUNT(*) as total
FROM movimentacoes
WHERE i_contas_financeiras IS NOT NULL;
