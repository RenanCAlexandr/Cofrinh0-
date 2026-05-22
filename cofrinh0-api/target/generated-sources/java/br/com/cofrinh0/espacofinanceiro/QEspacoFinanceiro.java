package br.com.cofrinh0.espacofinanceiro;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QEspacoFinanceiro is a Querydsl query type for EspacoFinanceiro
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QEspacoFinanceiro extends EntityPathBase<EspacoFinanceiro> {

    private static final long serialVersionUID = 702357616L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QEspacoFinanceiro espacoFinanceiro = new QEspacoFinanceiro("espacoFinanceiro");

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

    public final br.com.cofrinh0.usuario.QUsuario criador;

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final StringPath nome = createString("nome");

    public QEspacoFinanceiro(String variable) {
        this(EspacoFinanceiro.class, forVariable(variable), INITS);
    }

    public QEspacoFinanceiro(Path<? extends EspacoFinanceiro> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QEspacoFinanceiro(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QEspacoFinanceiro(PathMetadata metadata, PathInits inits) {
        this(EspacoFinanceiro.class, metadata, inits);
    }

    public QEspacoFinanceiro(Class<? extends EspacoFinanceiro> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.criador = inits.isInitialized("criador") ? new br.com.cofrinh0.usuario.QUsuario(forProperty("criador")) : null;
    }

}

