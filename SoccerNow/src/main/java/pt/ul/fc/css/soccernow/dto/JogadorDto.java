package pt.ul.fc.css.soccernow.dto;

import pt.ul.fc.css.soccernow.entities.Jogador;

public class JogadorDto extends UtilizadorDto {

  boolean is_Gk;

  public JogadorDto(Long id, String nome, boolean is_Gk) {
    super(id, nome);
    this.is_Gk = is_Gk;
  }

  public JogadorDto() {}

  public boolean getPosition() {
    return is_Gk;
  }

  public static JogadorDto fromEntity(Jogador jogador) {
    JogadorDto dto = new JogadorDto();
    dto.setId(jogador.getId());
    dto.setNome(jogador.getNome());
    dto.setPosition(jogador.getPosition());
    return dto;
  }

  public Jogador toEntity() {
    Jogador jogador = new Jogador();
    jogador.setId(this.getId());
    jogador.setNome(this.getNome());
    jogador.setPosition(this.getPosition());
    return jogador;
  }

  public void setPosition(boolean is_Gk) {
    this.is_Gk = is_Gk;
  }
}
