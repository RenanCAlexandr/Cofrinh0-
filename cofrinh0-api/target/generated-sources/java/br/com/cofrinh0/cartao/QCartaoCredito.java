package br.com.cofrinh0.cartao;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QCartaoCredito is a Querydsl query type for CartaoCredito
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCartaoCredito extends EntityPathBase<CartaoCredito> {

    private static final long serialVersionUID = -18878394L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QCartaoCredito cartaoCredito = new QCartaoCredito("cartaoCredito");

    public final br.com.cofrinh0.comum.entidade.QEntidadeBase _super = new br.com.cofrinh0.comum.entidade.QEntidadeBase(this);

    public final BooleanPath ativo = createBoolean("ativo");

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

    public final StringPath bandeira = createString("bandeira");

    public final NumberPath<Integer> diaFechamento = createNumber("diaFechamento", Integer.class);

    public final NumberPath<Integer> diaVencimento = createNumber("diaVencimento", Integer.class);

    public final br.com.cofrinh0.espacofinanceiro.QEspacoFinanceiro espacoFinanceiro;

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final NumberPath<java.math.BigDecimal> limite = createNumber("limite", java.math.BigDecimal.class);

    public final StringPath nome = createString("nome");

    public QCartaoCredito(String variable) {
        this(CartaoCredito.class, forVariable(variable), INITS);
    }

    public QCartaoCredito(Path<? extends CartaoCredito> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QCartaoCredito(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QCartaoCredito(PathMetadata metadata, PathInits inits) {
        this(CartaoCredito.class, metadata, inits);
    }

    public QCartaoCredito(Class<? extends CartaoCredito> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.espacoFinanceiro = inits.isInitialized("espacoFinanceiro") ? new br.com.cofrinh0.espacofinanceiro.QEspacoFinanceiro(forProperty("espacoFinanceiro"), inits.get("espacoFinanceiro")) : null;
    }

}

