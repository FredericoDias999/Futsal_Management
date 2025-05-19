/*
package pt.ul.fc.css.soccernow.integration;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;
import pt.ul.fc.css.soccernow.entities.*;
import pt.ul.fc.css.soccernow.repositories.*;

@Component
public class IntegrationTestUtils {

  private final UtilizadorRepository utilizadorRepository;
  private final JogadorRepository jogadorRepository;
  private final ArbitroRepository arbitroRepository;
  private final EstatisticasRepository estatisticasRepository;
  private final CartaoRepository cartaoRepository;
  private final GoloRepository goloRepository;
  private final EquipaRepository equipaRepository;
  private final TitularRepository titularRepository;
  private final JogoRepository jogoRepository;

  public IntegrationTestUtils(
          UtilizadorRepository utilizadorRepository,
          JogadorRepository jogadorRepository,
          ArbitroRepository arbitroRepository,
          EstatisticasRepository estatisticasRepository,
          CartaoRepository cartaoRepository,
          GoloRepository goloRepository,
          EquipaRepository equipaRepository,
          TitularRepository titularRepository,
          JogoRepository jogoRepository) {

    this.utilizadorRepository = utilizadorRepository;
    this.jogadorRepository = jogadorRepository;
    this.arbitroRepository = arbitroRepository;
    this.estatisticasRepository = estatisticasRepository;
    this.cartaoRepository = cartaoRepository;
    this.goloRepository = goloRepository;
    this.equipaRepository = equipaRepository;
    this.titularRepository = titularRepository;
    this.jogoRepository = jogoRepository;
  }

  public Utilizador createAndSaveUtilizador(String nome) {
    Utilizador utilizador = new Utilizador();
    utilizador.setNome(nome);

    return utilizadorRepository.save(utilizador);
  }

  public Jogador createAndSaveJogador(String nome) {
    Jogador jogador = new Jogador();
    jogador.setNome(nome);
    jogador.setPosition(false);
    return jogadorRepository.save(jogador);
  }

  public Arbitro createAndSaveArbitro(String nome) {
    Arbitro arbitro = new Arbitro();
    arbitro.setNome(nome);
    arbitro.setCertificado(true);
    return arbitroRepository.save(arbitro);
  }

  public Estatisticas createAndSaveEstatisticas() {
    Estatisticas estatisticas = new Estatisticas();

    return estatisticasRepository.save(estatisticas);
  }
  public Cartao createAndSaveCartao() {
    Cartao cartao = new Cartao();
    cartao.setCartaoTipo(CartaoTipo.VERMELHO);

    Jogador jogador = createAndSaveJogador("Ronaldo");
    cartao.setJogador(jogador);

    Estatisticas estatistica = createAndSaveEstatisticas();
    cartao.setEstatisticas(estatistica);
    estatistica.addCartao(cartao);
    estatisticasRepository.save(estatistica);

    return cartaoRepository.save(cartao);
  }

  public Golo createAndSaveGolo() {
    Golo golo = new Golo();

    Jogador jogador = createAndSaveJogador("Ronaldo");
    golo.setJogador(jogador);


    Estatisticas estatistica = createAndSaveEstatisticas();
    golo.setEstatisticas(estatistica);
    estatistica.addCartao(golo);
    estatisticasRepository.save(estatistica);

    golo.setMinuteScored(20);
    return goloRepository.save(golo);
  }

  public Equipa createAndSaveEquipa(String nome) {
    Equipa equipa = new Equipa();
    equipa.setNome(nome);

    equipa.setJogadores();
    return equipaRepository.save(equipa);
  }

  public Titular createAndSaveTitular(String nome) {
    Titular titular = new Titular();
    // You can assign an equipa or other fields here if needed
    return titularRepository.save(titular);
  }

  public Jogo createAndSaveJogo() {
    Jogo jogo = new Jogo();
    jogo.setDate(LocalDate.now());
    jogo.setAmigavel(false);
    return jogoRepository.save(jogo);
  }

  // Optional: static methods for pure POJO creation
  public static Jogador createTestJogador(String nome) {
    Jogador jogador = new Jogador();
    jogador.setNome(nome);
    jogador.setPosition(false);
    return jogador;
  }

  public static List<Jogador> createTestJogadores() {
    List<Jogador> jogadores = new ArrayList<>();
    jogadores.add(createTestJogador("Messi"));
    jogadores.add(createTestJogador("Ronaldo"));
    jogadores.add(createTestJogador("Fred"));
    return jogadores;
  }
}
*/
