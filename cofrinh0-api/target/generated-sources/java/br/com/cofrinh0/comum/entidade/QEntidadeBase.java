package br.com.cofrinh0.comum.entidade;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QEntidadeBase is a Querydsl query type for EntidadeBase
 */
@Generated("com.querydsl.codegen.DefaultSupertypeSerializer")
public class QEntidadeBase extends EntityPathBase<EntidadeBase> {

    private static final long serialVersionUID = -1573539316L;

    public static final QEntidadeBase entidadeBase = new QEntidadeBase("entidadeBase");

    public final StringPath audAlteradoPor = createString("audAlteradoPor");

    public final StringPath audCriadoPor = createString("audCriadoPor");

    public final DateTimePath<java.time.LocalDateTime> audDhAlteracao = createDateTime("audDhAlteracao", java.time.LocalDateTime.class);

    public final DateTimePath<java.time.LocalDateTime> audDhCriacao = createDateTime("audDhCriacao", java.time.LocalDateTime.class);

    public final NumberPath<Integer> audVersao = createNumber("audVersao", Integer.class);

    public QEntidadeBase(String variable) {
        super(EntidadeBase.class, forVariable(variable));
    }

    public QEntidadeBase(Path<? extends EntidadeBase> path) {
        super(path.getType(), path.getMetadata());
    }

    public QEntidadeBase(PathMetadata metadata) {
        super(EntidadeBase.class, metadata);
    }

}

