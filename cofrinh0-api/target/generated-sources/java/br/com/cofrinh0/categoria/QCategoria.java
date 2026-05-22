package br.com.cofrinh0.categoria;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QCategoria is a Querydsl query type for Categoria
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCategoria extends EntityPathBase<Categoria> {

    private static final long serialVersionUID = 1131550906L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QCategoria categoria = new QCategoria("categoria");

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

    public final EnumPath<br.com.cofrinh0.movimentacao.TipoMovimentacao> tipo = createEnum("tipo", br.com.cofrinh0.movimentacao.TipoMovimentacao.class);

    public QCategoria(String variable) {
        this(Categoria.class, forVariable(variable), INITS);
    }

    public QCategoria(Path<? extends Categoria> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QCategoria(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QCategoria(PathMetadata metadata, PathInits inits) {
        this(Categoria.class, metadata, inits);
    }

    public QCategoria(Class<? extends Categoria> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.espacoFinanceiro = inits.isInitialized("espacoFinanceiro") ? new br.com.cofrinh0.espacofinanceiro.QEspacoFinanceiro(forProperty("espacoFinanceiro"), inits.get("espacoFinanceiro")) : null;
    }

}

