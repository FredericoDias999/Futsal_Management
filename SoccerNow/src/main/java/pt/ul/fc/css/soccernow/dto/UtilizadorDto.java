package pt.ul.fc.css.soccernow.dto;

public class UtilizadorDto{
    
    private Long pkId;

    private String nome;

    public UtilizadorDto(String nome) {
        this.nome = nome;
    }

    public UtilizadorDto() {}

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Long getPkId() {
        return pkId;
    }

    public void setPkId(Long pkId) {
        this.pkId = pkId;
    }
}

