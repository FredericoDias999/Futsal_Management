package pt.ul.fc.css.soccernow.entities;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class CampeonatoPontos extends Campeonato {

  @ElementCollection
  @CollectionTable(name = "pontuacoes", joinColumns = @JoinColumn(name = "campeonato_id"))
  private List<Pontuacao> pontuacoes = new ArrayList<>();

  // Getters and setters
  public List<Pontuacao> getPontuacoes() {
    return pontuacoes;
  }

  public void setPontuacoes(List<Pontuacao> pontuacoes) {
    this.pontuacoes = pontuacoes;
  }

  public boolean addJogo(Jogo jogo) {
    boolean hasCertifiedArbitro =
        (jogo.getArbitroPrincipal() != null && jogo.getArbitroPrincipal().isCertificado())
            || (jogo.getArbitros() != null
                && jogo.getArbitros().stream().anyMatch(arbitro -> arbitro.isCertificado()));

    if (!hasCertifiedArbitro) {
      return false;
    }

    this.getJogos().add(jogo);
    return true;
  }
}
