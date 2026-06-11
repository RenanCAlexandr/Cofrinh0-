package br.com.cofrinh0.cartao;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QParcela is a Querydsl query type for Parcela
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QParcela extends EntityPathBase<Parcela> {

    private static final long serialVersionUID = 37492438L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QParcela parcela = new QParcela("parcela");

    public final br.com.cofrinh0.comum.entidade.QEntidadeBase _super = new br.com.cofrinh0.comum.entidade.QEntidadeBase(this);

    //inherited
    public final StringPath audAlteradoPor = _super.audAlteradoPor;

    //inherited
    public final StringPath audCriadoPor = _super.audCriadoPor;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> audDhAlteracao = _super.audDhAlteracao;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> audDhCriacao = _super.audDhCriacao;

    //inherited
    public final NumberPath<Integer> audVersao = _super.audVersao;

    public final QCompraCartao compraCartao;

    public final DatePath<java.time.LocalDate> dtVencimento = createDate("dtVencimento", java.time.LocalDate.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final NumberPath<Integer> numeroParcela = createNumber("numeroParcela", Integer.class);

    public final NumberPath<java.math.BigDecimal> valor = createNumber("valor", java.math.BigDecimal.class);

    public QParcela(String variable) {
        this(Parcela.class, forVariable(variable), INITS);
    }

    public QParcela(Path<? extends Parcela> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QParcela(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QParcela(PathMetadata metadata, PathInits inits) {
        this(Parcela.class, metadata, inits);
    }

    public QParcela(Class<? extends Parcela> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.compraCartao = inits.isInitialized("compraCartao") ? new QCompraCartao(forProperty("compraCartao"), inits.get("compraCartao")) : null;
    }

}

