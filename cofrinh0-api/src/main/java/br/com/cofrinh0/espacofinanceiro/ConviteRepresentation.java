package br.com.cofrinh0.espacofinanceiro;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;

public class ConviteRepresentation {

    private Long id;
    private String emailConvidado;
    private String status;
    private String espacoFinanceiroNome;

    public ConviteRepresentation() {
    }

    public ConviteRepresentation(final Convite convite) {
        this.id = convite.getId();
        this.emailConvidado = convite.getEmailConvidado();
        this.status = convite.getStatus().name();
        this.espacoFinanceiroNome = convite.getEspacoFinanceiro().getNome();
    }

    public Long getId() {
        return id;
    }

    public String getEmailConvidado() {
        return emailConvidado;
    }

    public String getStatus() {
        return status;
    }

    public String getEspacoFinanceiroNome() {
        return espacoFinanceiroNome;
    }

    public static class Criar {

        @NotEmpty
        @Email
        private String email;

        public String getEmail() {
            return email;
        }

        public void setEmail(final String email) {
            this.email = email;
        }
    }
}
