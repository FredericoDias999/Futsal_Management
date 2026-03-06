package pt.ul.fc.css.soccernow.dto;

import java.util.List;

import pt.ul.fc.css.soccernow.entities.Titular;
import pt.ul.fc.css.soccernow.mappers.JogadorMapper;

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
    TitularDto dto = new TitularDto();

    dto.setId(titular.getId());
    dto.setNome(titular.getNome());
    dto.setEquipaId(titular.getEquipa().getId()); // Assuming getEquipa() is not null

    // Convert GK
    if (titular.getGk() != null) {
        dto.setGk(JogadorMapper.toDto(titular.getGk())); // or JogadorDto.fromEntity()
    }

    // Convert jogadores list
    if (titular.getJogadores() != null) {
        dto.setJogadores(
            titular.getJogadores().stream()
                .map(JogadorMapper::toDto) // or JogadorDto::fromEntity if static
                .toList()
        );
    }

    return dto;
}

}
