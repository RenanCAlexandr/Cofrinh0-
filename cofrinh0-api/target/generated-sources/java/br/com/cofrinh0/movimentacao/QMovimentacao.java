package br.com.cofrinh0.movimentacao;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QMovimentacao is a Querydsl query type for Movimentacao
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMovimentacao extends EntityPathBase<Movimentacao> {

    private static final long serialVersionUID = 2127200592L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QMovimentacao movimentacao = new QMovimentacao("movimentacao");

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

    public final br.com.cofrinh0.categoria.QCategoria categoria;

    public final br.com.cofrinh0.conta.QContaFinanceira contaFinanceira;

    public final StringPath descricao = createString("descricao");

    public final DatePath<java.time.LocalDate> dtMovimentacao = createDate("dtMovimentacao", java.time.LocalDate.class);

    public final br.com.cofrinh0.espacofinanceiro.QEspacoFinanceiro espacoFinanceiro;

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final br.com.cofrinh0.usuario.QUsuario responsavel;

    public final EnumPath<TipoMovimentacao> tipo = createEnum("tipo", TipoMovimentacao.class);

    public final NumberPath<java.math.BigDecimal> valor = createNumber("valor", java.math.BigDecimal.class);

    public QMovimentacao(String variable) {
        this(Movimentacao.class, forVariable(variable), INITS);
    }

    public QMovimentacao(Path<? extends Movimentacao> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QMovimentacao(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QMovimentacao(PathMetadata metadata, PathInits inits) {
        this(Movimentacao.class, metadata, inits);
    }

    public QMovimentacao(Class<? extends Movimentacao> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.categoria = inits.isInitialized("categoria") ? new br.com.cofrinh0.categoria.QCategoria(forProperty("categoria"), inits.get("categoria")) : null;
        this.contaFinanceira = inits.isInitialized("contaFinanceira") ? new br.com.cofrinh0.conta.QContaFinanceira(forProperty("contaFinanceira"), inits.get("contaFinanceira")) : null;
        this.espacoFinanceiro = inits.isInitialized("espacoFinanceiro") ? new br.com.cofrinh0.espacofinanceiro.QEspacoFinanceiro(forProperty("espacoFinanceiro"), inits.get("espacoFinanceiro")) : null;
        this.responsavel = inits.isInitialized("responsavel") ? new br.com.cofrinh0.usuario.QUsuario(forProperty("responsavel")) : null;
    }

}

