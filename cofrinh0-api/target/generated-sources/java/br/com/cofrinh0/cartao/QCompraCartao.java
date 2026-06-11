package br.com.cofrinh0.cartao;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QCompraCartao is a Querydsl query type for CompraCartao
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCompraCartao extends EntityPathBase<CompraCartao> {

    private static final long serialVersionUID = 1350262734L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QCompraCartao compraCartao = new QCompraCartao("compraCartao");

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

    public final QCartaoCredito cartaoCredito;

    public final br.com.cofrinh0.categoria.QCategoria categoria;

    public final StringPath descricao = createString("descricao");

    public final DatePath<java.time.LocalDate> dtCompra = createDate("dtCompra", java.time.LocalDate.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final NumberPath<Integer> quantidadeParcelas = createNumber("quantidadeParcelas", Integer.class);

    public final br.com.cofrinh0.usuario.QUsuario responsavel;

    public final NumberPath<java.math.BigDecimal> valorTotal = createNumber("valorTotal", java.math.BigDecimal.class);

    public QCompraCartao(String variable) {
        this(CompraCartao.class, forVariable(variable), INITS);
    }

    public QCompraCartao(Path<? extends CompraCartao> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QCompraCartao(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QCompraCartao(PathMetadata metadata, PathInits inits) {
        this(CompraCartao.class, metadata, inits);
    }

    public QCompraCartao(Class<? extends CompraCartao> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.cartaoCredito = inits.isInitialized("cartaoCredito") ? new QCartaoCredito(forProperty("cartaoCredito"), inits.get("cartaoCredito")) : null;
        this.categoria = inits.isInitialized("categoria") ? new br.com.cofrinh0.categoria.QCategoria(forProperty("categoria"), inits.get("categoria")) : null;
        this.responsavel = inits.isInitialized("responsavel") ? new br.com.cofrinh0.usuario.QUsuario(forProperty("responsavel")) : null;
    }

}

