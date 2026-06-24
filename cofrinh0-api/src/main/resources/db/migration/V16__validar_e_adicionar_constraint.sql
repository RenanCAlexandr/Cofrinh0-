-- FASE 0: Migração Step 4/4 - Validar e tornar obrigatória a conta
-- Adiciona foreign key e NOT NULL após garantir que todos os registros têm conta

-- 1. Validação: Verificar se há movimentações orphãs
DO $$
BEGIN
    IF EXISTS (
        SELECT 1 FROM movimentacoes 
        WHERE i_contas_financeiras IS NULL
    ) THEN
        RAISE EXCEPTION 'Erro: Existem movimentações sem conta vinculada. Execute migração anterior primeiro.';
    END IF;
END $$;

-- 2. Adicionar NOT NULL constraint
ALTER TABLE movimentacoes
ALTER COLUMN i_contas_financeiras SET NOT NULL;

-- 3. Adicionar foreign key
ALTER TABLE movimentacoes
ADD CONSTRAINT fk_movimentacoes_contas 
FOREIGN KEY (i_contas_financeiras) REFERENCES contas_financeiras (id);

-- 4. Atualizar constraint de tipo para incluir novo tipo PAGAMENTO_FATURA
-- Primeiro, remover constraint antigo
ALTER TABLE movimentacoes
DROP CONSTRAINT ck_movimentacoes_tipo;

-- Depois, adicionar novo constraint com tipos atualizados
ALTER TABLE movimentacoes
ADD CONSTRAINT ck_movimentacoes_tipo CHECK (tipo IN ('ENTRADA', 'SAIDA', 'PAGAMENTO_FATURA'));

-- 5. Criar índices para performance
CREATE INDEX idx_movimentacoes_contas ON movimentacoes (i_contas_financeiras);
CREATE INDEX idx_movimentacoes_tipo ON movimentacoes (tipo);

-- Verificação final
SELECT 
    'Migração concluída' as status,
    COUNT(*) as movimentacoes_com_conta
FROM movimentacoes
WHERE i_contas_financeiras IS NOT NULL;
