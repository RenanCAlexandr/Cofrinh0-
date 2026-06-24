-- FASE 0: Migração Step 2/4 - Criar conta "Padrão" para cada espaço
-- Uma conta por espaço financeiro para dados legados

INSERT INTO contas_financeiras (
    i_espacos_financeiros,
    nome,
    tipo,
    saldo_inicial,
    ativo,
    aud_criado_por,
    aud_dh_criacao,
    aud_versao
)
SELECT
    ef.id,
    'Padrão',
    'CORRENTE',
    0.00,
    TRUE,
    'SISTEMA',
    NOW(),
    1
FROM espacos_financeiros ef
WHERE NOT EXISTS (
    SELECT 1 FROM contas_financeiras cf 
    WHERE cf.i_espacos_financeiros = ef.id
    AND cf.nome = 'Padrão'
);

-- Verificar resultado
SELECT COUNT(*) as contas_criadas FROM contas_financeiras WHERE nome = 'Padrão';
