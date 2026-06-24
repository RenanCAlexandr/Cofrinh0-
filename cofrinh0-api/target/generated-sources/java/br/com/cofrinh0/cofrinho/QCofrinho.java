package br.com.cofrinh0.cofrinho;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QCofrinho is a Querydsl query type for Cofrinho
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCofrinho extends EntityPathBase<Cofrinho> {

    private static final long serialVersionUID = 144106992L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QCofrinho cofrinho = new QCofrinho("cofrinho");

    public final BooleanPath ativo = createBoolean("ativo");

    public final DatePath<java.time.LocalDate> dataPrevista = createDate("dataPrevista", java.time.LocalDate.class);

    public final StringPath descricao = createString("descricao");

    public final DateTimePath<java.time.LocalDateTime> dtCriacao = createDateTime("dtCriacao", java.time.LocalDateTime.class);

    public final DateTimePath<java.time.LocalDateTime> dtUltimaAtualizacao = createDateTime("dtUltimaAtualizacao", java.time.LocalDateTime.class);

    public final br.com.cofrinh0.espacofinanceiro.QEspacoFinanceiro espacoFinanceiro;

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final StringPath nome = createString("nome");

    public final EnumPath<StatusCofrinho> status = createEnum("status", StatusCofrinho.class);

    public final NumberPath<java.math.BigDecimal> valorAlvo = createNumber("valorAlvo", java.math.BigDecimal.class);

    public QCofrinho(String variable) {
        this(Cofrinho.class, forVariable(variable), INITS);
    }

    public QCofrinho(Path<? extends Cofrinho> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QCofrinho(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QCofrinho(PathMetadata metadata, PathInits inits) {
        this(Cofrinho.class, metadata, inits);
    }

    public QCofrinho(Class<? extends Cofrinho> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.espacoFinanceiro = inits.isInitialized("espacoFinanceiro") ? new br.com.cofrinh0.espacofinanceiro.QEspacoFinanceiro(forProperty("espacoFinanceiro"), inits.get("espacoFinanceiro")) : null;
    }

}

