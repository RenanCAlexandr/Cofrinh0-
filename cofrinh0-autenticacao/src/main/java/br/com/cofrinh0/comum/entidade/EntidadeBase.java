package br.com.cofrinh0.comum.entidade;

import javax.persistence.Column;
import javax.persistence.MappedSuperclass;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;
import javax.persistence.Version;
import java.time.LocalDateTime;

@MappedSuperclass
public abstract class EntidadeBase {

    @Column(name = "aud_criado_por", length = 16)
    private String audCriadoPor;

    @Column(name = "aud_dh_criacao")
    private LocalDateTime audDhCriacao;

    @Version
    @Column(name = "aud_versao")
    private Integer audVersao;

    @Column(name = "aud_dh_alteracao")
    private LocalDateTime audDhAlteracao;

    @Column(name = "aud_alterado_por", length = 16)
    private String audAlteradoPor;

    @PrePersist
    protected void prePersist() {
        this.audDhCriacao = LocalDateTime.now();
    }

    @PreUpdate
    protected void preUpdate() {
        this.audDhAlteracao = LocalDateTime.now();
    }

    public String getAudCriadoPor() {
        return audCriadoPor;
    }

    public LocalDateTime getAudDhCriacao() {
        return audDhCriacao;
    }

    public Integer getAudVersao() {
        return audVersao;
    }

    public LocalDateTime getAudDhAlteracao() {
        return audDhAlteracao;
    }

    public String getAudAlteradoPor() {
        return audAlteradoPor;
    }

    protected void setAudCriadoPor(final String audCriadoPor) {
        this.audCriadoPor = audCriadoPor;
    }

    protected void setAudAlteradoPor(final String audAlteradoPor) {
        this.audAlteradoPor = audAlteradoPor;
    }
}
