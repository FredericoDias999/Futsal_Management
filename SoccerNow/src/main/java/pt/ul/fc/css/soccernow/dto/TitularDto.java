package pt.ul.fc.css.soccernow.dto;

import java.util.List;

public class TitularDto {
    private Long pkId;
    private List<JogadorDto> titulares;
    private JogadorDto gk;

    public Long getPkId() {
        return pkId;
    }

    public void setPkId(Long pkId) {
        this.pkId = pkId;
    }

    public List<JogadorDto> getTitulares() {
        return titulares;
    }

    public void setTitulares(List<JogadorDto> titulares) {
        this.titulares = titulares;
    }

    public JogadorDto getGk() {
        return gk;
    }
    
    public void setGk(JogadorDto gk) {
        this.gk = gk;
    }


}
