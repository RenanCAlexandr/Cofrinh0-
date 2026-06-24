package br.com.cofrinh0.conta;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QContaFinanceira is a Querydsl query type for ContaFinanceira
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QContaFinanceira extends EntityPathBase<ContaFinanceira> {

    private static final long serialVersionUID = 485444752L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QContaFinanceira contaFinanceira = new QContaFinanceira("contaFinanceira");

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

    public final br.com.cofrinh0.espacofinanceiro.QEspacoFinanceiro espacoFinanceiro;

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final StringPath nome = createString("nome");

    public final NumberPath<java.math.BigDecimal> saldoInicial = createNumber("saldoInicial", java.math.BigDecimal.class);

    public final EnumPath<TipoContaFinanceira> tipo = createEnum("tipo", TipoContaFinanceira.class);

    public QContaFinanceira(String variable) {
        this(ContaFinanceira.class, forVariable(variable), INITS);
    }

    public QContaFinanceira(Path<? extends ContaFinanceira> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QContaFinanceira(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QContaFinanceira(PathMetadata metadata, PathInits inits) {
        this(ContaFinanceira.class, metadata, inits);
    }

    public QContaFinanceira(Class<? extends ContaFinanceira> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.espacoFinanceiro = inits.isInitialized("espacoFinanceiro") ? new br.com.cofrinh0.espacofinanceiro.QEspacoFinanceiro(forProperty("espacoFinanceiro"), inits.get("espacoFinanceiro")) : null;
    }

}

