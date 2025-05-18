package pt.ul.fc.css.soccernow.integration;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import pt.ul.fc.css.soccernow.entities.*;

@SpringBootTest
@AutoConfigureMockMvc
public class IntegrationTestUtils {

  public static Jogador createTestJogador(String nome) {
    Jogador jogador = new Jogador();
    jogador.setNome(nome);
    jogador.setPosition(false);
    return jogador;
  }

  public static Arbitro createTestArbitro(String nome) {
    Arbitro arbitro = new Arbitro();
    arbitro.setNome(nome);
    arbitro.setCertificado(true);
    return arbitro;
  }

  public static Golo createTestGolo(Jogador jogador, int minute, Estatisticas es) {
    Golo golo = new Golo();
    golo.setMinuteScored(minute);
    golo.setJogador(jogador);
    golo.setEstatisticas(es);
    return golo;
  }

  public static Equipa createTestEquipa(String nome) {
    Equipa equipa = new Equipa();
    equipa.setNome(nome);

    return equipa;
  }

  public static List<Jogador> createTestJogaores() {
    List<Jogador> jogadores = new ArrayList<>();
    Jogador messi = createTestJogador("Messi");
    Jogador roanldo = createTestJogador("Ronaldo");
    Jogador fred = createTestJogador("Fred");

    jogadores.add(messi);
    jogadores.add(roanldo);
    jogadores.add(fred);

    return jogadores;
  }

  public static Jogo createTestJogo() {
    Jogo jogo = new Jogo();
    jogo.setDate(LocalDate.now());
    jogo.setAmigavel(false);

    return jogo;
  }

  public static Utilizador createTestUtilizador(String nome) {
    return new Utilizador(nome);
  }
}
