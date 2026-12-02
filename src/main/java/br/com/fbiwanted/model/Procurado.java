package br.com.fbiwanted.model;

import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "procurados")
public class Procurado {

    @Id
    private String id;

    private String fbiUid;

    @NotBlank(message = "O título é obrigatório")
    private String titulo;

    private String descricao;
    private String recompensa;
    private String imagemUrl;
    private String statusInvestigacao;
    private String observacoesUsuario;

    public Procurado() {
    }

    public Procurado(
            String id,
            String fbiUid,
            String titulo,
            String descricao,
            String recompensa,
            String imagemUrl,
            String statusInvestigacao,
            String observacoesUsuario
    ) {
        this.id = id;
        this.fbiUid = fbiUid;
        this.titulo = titulo;
        this.descricao = descricao;
        this.recompensa = recompensa;
        this.imagemUrl = imagemUrl;
        this.statusInvestigacao = statusInvestigacao;
        this.observacoesUsuario = observacoesUsuario;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFbiUid() {
        return fbiUid;
    }

    public void setFbiUid(String fbiUid) {
        this.fbiUid = fbiUid;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getRecompensa() {
        return recompensa;
    }

    public void setRecompensa(String recompensa) {
        this.recompensa = recompensa;
    }

    public String getImagemUrl() {
        return imagemUrl;
    }

    public void setImagemUrl(String imagemUrl) {
        this.imagemUrl = imagemUrl;
    }

    public String getStatusInvestigacao() {
        return statusInvestigacao;
    }

    public void setStatusInvestigacao(String statusInvestigacao) {
        this.statusInvestigacao = statusInvestigacao;
    }

    public String getObservacoesUsuario() {
        return observacoesUsuario;
    }

    public void setObservacoesUsuario(String observacoesUsuario) {
        this.observacoesUsuario = observacoesUsuario;
    }
}
