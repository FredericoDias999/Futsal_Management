package pt.ul.fc.css.soccernow.dto;

import java.util.ArrayList;
import java.util.List;

import pt.ul.fc.css.soccernow.entities.Equipa;
import pt.ul.fc.css.soccernow.mappers.JogadorMapper;

public class EquipaDto {
  private Long id;
  private String nome;
  private List<JogadorDto> jogadores = new ArrayList<>();
  private TitularDto equipaInicial;

  private List<JogoDto> historicoJogos = new ArrayList<>();
  private List<ConquistaDto> conquistas = new ArrayList<>();

  public EquipaDto() {
    this.jogadores = new ArrayList<>();
  }

  public EquipaDto(String nome, List<JogadorDto> jogadores) {
    this.nome = nome;
    this.jogadores = jogadores;
  }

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

  public TitularDto getEquipaInicial() {
    return equipaInicial;
  }

  public void setEquipaInicial(TitularDto equipaInicial) {
    this.equipaInicial = equipaInicial;
  }

  public List<JogoDto> getHistoricoJogos() {
    return historicoJogos;
  }

  public void setHistoricoJogos(List<JogoDto> historicoJogos) {
    this.historicoJogos = historicoJogos;
  }

  public List<ConquistaDto> getConquistas() {
    return conquistas;
  }

  public void setConquistas(List<ConquistaDto> conquistas) {
    this.conquistas = conquistas;
  }

  public static EquipaDto fromEntity(Equipa equipa) {
    EquipaDto dto = new EquipaDto();
    dto.setId(equipa.getId());
    dto.setNome(equipa.getNome());

    if (equipa.getJogadores() != null) {
        dto.setJogadores(
            equipa.getJogadores().stream()
                .map(JogadorMapper::toDto) // Make sure this method exists
                .toList()
        );
    }

    if (equipa.getEquipaInicial() != null) {
        dto.setEquipaInicial(TitularDto.fromEntity(equipa.getEquipaInicial())); // Also ensure this exists
    }

    if (equipa.getHistoricoJogos() != null) {
        dto.setHistoricoJogos(
            equipa.getHistoricoJogos().stream()
                .map(JogoDto::fromEntity)
                .toList()
        );
    }

    if (equipa.getConquistas() != null) {
        dto.setConquistas(
            equipa.getConquistas().stream()
                .map(ConquistaDto::fromEntity)
                .toList()
        );
    }

    return dto;
}

}
