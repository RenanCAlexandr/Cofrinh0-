package br.com.cofrinh0.comum.entidade;

public abstract class EntityBuilder<E extends EntidadeBase> {

    protected abstract E construir();

    public final E build() {
        return construir();
    }
}
