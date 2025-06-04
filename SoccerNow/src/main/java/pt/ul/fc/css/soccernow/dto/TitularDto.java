package pt.ul.fc.css.soccernow.dto;

import java.util.List;

import pt.ul.fc.css.soccernow.entities.Titular;

public class TitularDto {
  private Long id;

  private String nome;

  private List<JogadorDto> jogadores;
  private JogadorDto gk;
  private Long equipaId;

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public List<JogadorDto> getJogadores() {
    return jogadores;
  }

  public void setJogadores(List<JogadorDto> jogadores) {
    this.jogadores = jogadores;
  }

  public JogadorDto getGk() {
    return gk;
  }

  public void setGk(JogadorDto gk) {
    this.gk = gk;
  }

  public Long getEquipaId() {
    return equipaId;
  }

  public void setEquipaId(Long equipaId) {
    this.equipaId = equipaId;
  }

  public static TitularDto fromEntity(Titular titular) {
    if (titular == null) return null;

    TitularDto dto = new TitularDto();
    dto.setId(titular.getId());

    // Assuming getTitulares() returns a list of Jogador entities
    if (titular.getJogadores() != null) {
      dto.setTitularesId(
        titular.getJogadores().stream()
          .map(j -> j.getId())
          .toList()
      );
    }

    // Assuming getGk() returns a Jogador entity
    if (titular.getGk() != null) {
      dto.setGkId(titular.getGk().getId());
    }

    return dto;
  }
}
