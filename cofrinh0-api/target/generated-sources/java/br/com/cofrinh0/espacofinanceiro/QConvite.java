package br.com.cofrinh0.espacofinanceiro;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QConvite is a Querydsl query type for Convite
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QConvite extends EntityPathBase<Convite> {

    private static final long serialVersionUID = -2029173555L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QConvite convite = new QConvite("convite");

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

    public final StringPath emailConvidado = createString("emailConvidado");

    public final QEspacoFinanceiro espacoFinanceiro;

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final EnumPath<StatusConvite> status = createEnum("status", StatusConvite.class);

    public QConvite(String variable) {
        this(Convite.class, forVariable(variable), INITS);
    }

    public QConvite(Path<? extends Convite> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QConvite(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QConvite(PathMetadata metadata, PathInits inits) {
        this(Convite.class, metadata, inits);
    }

    public QConvite(Class<? extends Convite> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.espacoFinanceiro = inits.isInitialized("espacoFinanceiro") ? new QEspacoFinanceiro(forProperty("espacoFinanceiro"), inits.get("espacoFinanceiro")) : null;
    }

}

