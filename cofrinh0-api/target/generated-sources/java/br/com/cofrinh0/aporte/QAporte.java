package br.com.cofrinh0.aporte;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QAporte is a Querydsl query type for Aporte
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QAporte extends EntityPathBase<Aporte> {

    private static final long serialVersionUID = -234850160L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QAporte aporte = new QAporte("aporte");

    public final BooleanPath ativo = createBoolean("ativo");

    public final br.com.cofrinh0.cofrinho.QCofrinho cofrinho;

    public final DatePath<java.time.LocalDate> dataAporte = createDate("dataAporte", java.time.LocalDate.class);

    public final StringPath descricao = createString("descricao");

    public final DateTimePath<java.time.LocalDateTime> dtCriacao = createDateTime("dtCriacao", java.time.LocalDateTime.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final br.com.cofrinh0.usuario.QUsuario responsavel;

    public final NumberPath<java.math.BigDecimal> valor = createNumber("valor", java.math.BigDecimal.class);

    public QAporte(String variable) {
        this(Aporte.class, forVariable(variable), INITS);
    }

    public QAporte(Path<? extends Aporte> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QAporte(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QAporte(PathMetadata metadata, PathInits inits) {
        this(Aporte.class, metadata, inits);
    }

    public QAporte(Class<? extends Aporte> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.cofrinho = inits.isInitialized("cofrinho") ? new br.com.cofrinh0.cofrinho.QCofrinho(forProperty("cofrinho"), inits.get("cofrinho")) : null;
        this.responsavel = inits.isInitialized("responsavel") ? new br.com.cofrinh0.usuario.QUsuario(forProperty("responsavel")) : null;
    }

}

