package br.com.cofrinh0.espacofinanceiro;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QParticipante is a Querydsl query type for Participante
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QParticipante extends EntityPathBase<Participante> {

    private static final long serialVersionUID = -1301235701L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QParticipante participante = new QParticipante("participante");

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

    public final QEspacoFinanceiro espacoFinanceiro;

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final EnumPath<PapelParticipante> papel = createEnum("papel", PapelParticipante.class);

    public final br.com.cofrinh0.usuario.QUsuario usuario;

    public QParticipante(String variable) {
        this(Participante.class, forVariable(variable), INITS);
    }

    public QParticipante(Path<? extends Participante> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QParticipante(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QParticipante(PathMetadata metadata, PathInits inits) {
        this(Participante.class, metadata, inits);
    }

    public QParticipante(Class<? extends Participante> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.espacoFinanceiro = inits.isInitialized("espacoFinanceiro") ? new QEspacoFinanceiro(forProperty("espacoFinanceiro"), inits.get("espacoFinanceiro")) : null;
        this.usuario = inits.isInitialized("usuario") ? new br.com.cofrinh0.usuario.QUsuario(forProperty("usuario")) : null;
    }

}

