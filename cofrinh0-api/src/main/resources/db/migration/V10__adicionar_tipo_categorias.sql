ALTER TABLE categorias ADD COLUMN tipo VARCHAR(10) NULL;

COMMENT ON COLUMN categorias.tipo IS 'Tipo da categoria: ENTRADA ou SAIDA. NULL permite uso em ambos.';
