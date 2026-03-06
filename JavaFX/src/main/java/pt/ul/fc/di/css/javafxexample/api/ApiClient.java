package pt.ul.fc.di.css.javafxexample.api;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import pt.ul.fc.di.css.javafxexample.dto.*;
import pt.ul.fc.di.css.javafxexample.models.ResultadoJogo;

public class ApiClient {

  private static final String BASE_URL = "http://localhost:8080/api";
  private static final HttpClient client = HttpClient.newHttpClient();
  private static final ObjectMapper mapper = new ObjectMapper();

  // UTILIZADOR

  public static boolean createJogador(JogadorDto jogador) throws Exception {
    String json = mapper.writeValueAsString(jogador);

    HttpRequest request =
        HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + "/jogadores"))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(json))
            .build();

    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

    if (response.statusCode() == 201) {
      return true; // sucesso
    } else if (response.statusCode() == 404) {
      return false; // não encontrado
    } else {
      throw new RuntimeException("Erro ao criar jogador. Código HTTP: " + response.statusCode());
    }
  }

  public static boolean createArbitro(ArbitroDto arbitro) throws Exception {
    String json = mapper.writeValueAsString(arbitro);

    HttpRequest request =
        HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + "/arbitros"))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(json))
            .build();

    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

    if (response.statusCode() == 201) {
      return true; // sucesso
    } else if (response.statusCode() == 404) {
      return false; // não encontrado
    } else {
      throw new RuntimeException("Erro ao criar jogador. Código HTTP: " + response.statusCode());
    }
  }

  public static List<UtilizadorDto> getAllUtilizadores() throws Exception {
    HttpRequest request =
        HttpRequest.newBuilder().uri(URI.create(BASE_URL + "/utilizadores")).GET().build();

    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

    if (response.statusCode() == 200) {
      return mapper.readValue(response.body(), new TypeReference<List<UtilizadorDto>>() {});
    } else if (response.statusCode() == 404) {
      return null;
    } else {
      throw new RuntimeException(
          "Erro ao procurar utilizadores. Código HTTP: " + response.statusCode());
    }
  }

  public static List<JogadorDto> getJogadores() throws Exception {
    HttpRequest request =
        HttpRequest.newBuilder().uri(URI.create(BASE_URL + "/jogadores")).GET().build();

    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

    if (response.statusCode() == 200) {
      return mapper.readValue(response.body(), new TypeReference<List<JogadorDto>>() {});
    } else if (response.statusCode() == 404) {
      return null;
    } else {
      throw new RuntimeException(
          "Erro ao procurar jogadores. Código HTTP: " + response.statusCode());
    }
  }

  public static boolean updateJogador(Long id, JogadorDto jogador) throws Exception {
    String json = mapper.writeValueAsString(jogador);

    HttpRequest request =
        HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + "/jogadores/" + id))
            .header("Content-Type", "application/json")
            .PUT(HttpRequest.BodyPublishers.ofString(json))
            .build();

    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

    if (response.statusCode() == 200) {
      return true; // sucesso
    } else if (response.statusCode() == 404) {
      return false; // não encontrado
    } else {
      throw new RuntimeException(
          "Erro ao atualizar jogador. Código HTTP: " + response.statusCode());
    }
  }

  public static boolean deleteJogador(Long id) throws Exception {
    HttpRequest request =
        HttpRequest.newBuilder().uri(URI.create(BASE_URL + "/jogadores/" + id)).DELETE().build();

    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

    if (response.statusCode() == 204) {
      return true; // sucesso
    } else if (response.statusCode() == 404) {
      return false; // não encontrado
    } else {
      throw new RuntimeException("Erro ao apagar jogador. Código HTTP: " + response.statusCode());
    }
  }

  public static boolean updateArbitro(Long id, ArbitroDto arbitro) throws Exception {
    String json = mapper.writeValueAsString(arbitro);

    HttpRequest request =
        HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + "/arbitros/" + id))
            .header("Content-Type", "application/json")
            .PUT(HttpRequest.BodyPublishers.ofString(json))
            .build();

    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

    if (response.statusCode() == 200) {
      return true; // sucesso
    } else if (response.statusCode() == 404) {
      return false; // não encontrado
    } else {
      throw new RuntimeException(
          "Erro ao atualizar jogador. Código HTTP: " + response.statusCode());
    }
  }

  public static boolean deleteArbitro(Long id) throws Exception {
    HttpRequest request =
        HttpRequest.newBuilder().uri(URI.create(BASE_URL + "/arbitros/" + id)).DELETE().build();

    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

    if (response.statusCode() == 204) {
      return true; // sucesso
    } else if (response.statusCode() == 404) {
      return false; // não encontrado
    } else {
      throw new RuntimeException("Erro ao apagar jogador. Código HTTP: " + response.statusCode());
    }
  }

  // EQUIPA

  public static List<EquipaDto> getAllEquipas() throws Exception {
    HttpRequest request =
        HttpRequest.newBuilder().uri(URI.create(BASE_URL + "/equipas")).GET().build();

    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

    if (response.statusCode() != 200) {
      throw new RuntimeException("Erro ao buscar equipas.");
    }

    return mapper.readValue(response.body(), new TypeReference<List<EquipaDto>>() {});
  }

  public static EquipaDto getEquipa(Long id) throws Exception {
    HttpRequest request =
        HttpRequest.newBuilder().uri(URI.create(BASE_URL + "/equipas/" + id)).GET().build();

    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

    if (response.statusCode() == 200) {
      return mapper.readValue(response.body(), EquipaDto.class);
    } else if (response.statusCode() == 404) {
      return null;
    } else {
      throw new RuntimeException("Erro ao procurar equipa. Código HTTP: " + response.statusCode());
    }
  }

  public static boolean createEquipa(EquipaDto equipa) throws Exception {
    String json = mapper.writeValueAsString(equipa);

    HttpRequest request =
        HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + "/equipas"))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(json))
            .build();

    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

    if (response.statusCode() == 201) {
      return true; // sucesso
    } else if (response.statusCode() == 404) {
      return false; // não encontrado
    } else {
      throw new RuntimeException("Erro ao criar equipa. Código HTTP: " + response.statusCode());
    }
  }

  public static boolean updateEquipa(Long id, EquipaDto equipa) throws Exception {
    String json = mapper.writeValueAsString(equipa);

    System.out.println(json);

    System.err.println("equipaId " + id);
    System.err.println("equipaId2 " + equipa.getId());
    System.err.println("equipaInicial " + equipa.getEquipaInicial());
    System.err.println("equipanome " + equipa.getNome());
    System.err.println("equipaJogadores " + equipa.getJogadores());

    HttpRequest request =
        HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + "/equipas/" + id))
            .header("Content-Type", "application/json")
            .PUT(HttpRequest.BodyPublishers.ofString(json))
            .build();

    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

    System.err.println(response.body());
    if (response.statusCode() == 200) {
      return true; // sucesso
    } else if (response.statusCode() == 404) {
      return false; // não encontrado
    } else {
      throw new RuntimeException("Erro ao atualizar equipa. Código HTTP: " + response.statusCode());
    }
  }

  public static boolean addTitular(Long id, TitularDto titular) throws Exception {
    String json = mapper.writeValueAsString(titular);

    HttpRequest request =
        HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + "/equipas/" + id + "/titular"))
            .header("Content-Type", "application/json")
            .PUT(HttpRequest.BodyPublishers.ofString(json))
            .build();

    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

    System.out.println("Response JSON: " + response.body());

    if (response.statusCode() == 200) {
      return true; // sucesso
    } else if (response.statusCode() == 404) {
      return false; // não encontrado
    } else {
      throw new RuntimeException(
          "Erro ao adicionar titular. Código HTTP: " + response.statusCode());
    }
  }

  public static boolean deleteEquipa(Long id) throws Exception {
    HttpRequest request =
        HttpRequest.newBuilder().uri(URI.create(BASE_URL + "/equipas/" + id)).DELETE().build();

    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

    if (response.statusCode() == 204) {
      return true; // sucesso
    } else if (response.statusCode() == 404) {
      return false; // não encontrado
    } else {
      throw new RuntimeException("Erro ao apagar equipa. Código HTTP: " + response.statusCode());
    }
  }

  public static boolean addJogadorToEquipa(Long id, Long jogadorId) throws Exception {
    String json = mapper.writeValueAsString(jogadorId);
    
    HttpRequest request =
        HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + "/equipas/" + id + "/jogadores"))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(json))
            .build();

    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

    if (response.statusCode() == 200) {
      return true; // sucesso
    } else if (response.statusCode() == 404) {
      return false; // não encontrado
    } else {
      throw new RuntimeException(
          "Erro ao adicionar jogador a equipa. Código HTTP: " + response.statusCode());
    }
  }

  public static boolean removeJogadorFromEquipa(Long EquipaId, Long jogadorId) throws Exception {
    HttpRequest request =
        HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + "/equipas/" + EquipaId + "/jogadores/" + jogadorId))
            .DELETE()
            .build();

    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

    System.out.println("Response JSON: " + response.body());

    if (response.statusCode() == 200) {
      return true; // sucesso
    } else if (response.statusCode() == 404) {
      return false; // não encontrado
    } else {
      throw new RuntimeException(
          "Erro ao remover jogador da equipa. Código HTTP: " + response.statusCode());
    }
  }

  // JOGO

  public static List<JogoDto> getAllJogos() throws Exception {
    HttpRequest request =
        HttpRequest.newBuilder().uri(URI.create(BASE_URL + "/jogos")).GET().build();

    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

    if (response.statusCode() != 200) {
      throw new RuntimeException("Erro ao buscar jogos.");
    }

    return mapper.readValue(response.body(), new TypeReference<List<JogoDto>>() {});
  }

  public static boolean createJogo(JogoDto jogo) throws Exception {
    String json = mapper.writeValueAsString(jogo);

    System.out.println("JSON ENVIADO: " + json);

    HttpRequest request =
        HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + "/jogos"))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(json))
            .build();

    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

    if (response.statusCode() == 201) {
      return true; // sucesso
    } else if (response.statusCode() == 404) {
      return false; // não encontrado
    } else {
      throw new RuntimeException("Erro ao criar jogo. Código HTTP: " + response.statusCode());
    }
  }

  public static void submeterResultado(Long jogoId, ResultadoJogo resultado) throws Exception {
    HttpRequest request =
        HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + "/jogos/" + jogoId + "/resultado/" + resultado))
            .PUT(HttpRequest.BodyPublishers.noBody())
            .build();

    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
  }

  // CAMPEONATO

  public static List<CampeonatoPontosDto> getAllCampeonatosPontos() throws Exception {
    HttpRequest request =
        HttpRequest.newBuilder().uri(URI.create(BASE_URL + "/campeonatoPontos")).GET().build();

    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

    if (response.statusCode() != 200) {
      throw new RuntimeException("Erro ao buscar campeonatos.");
    }

    return mapper.readValue(response.body(), new TypeReference<List<CampeonatoPontosDto>>() {});
  }

  public static boolean createCampeonatoPontos(CampeonatoPontosDto campeonato) throws Exception {
    String json = mapper.writeValueAsString(campeonato);

    HttpRequest request =
        HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + "/campeonatoPontos"))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(json))
            .build();

    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

    if (response.statusCode() == 201) {
      return true; // sucesso
    } else if (response.statusCode() == 404) {
      return false; // não encontrado
    } else {
      throw new RuntimeException("Erro ao criar campeonato. Código HTTP: " + response.statusCode());
    }
  }

  public static boolean updateCampeonatoPontos(Long id, CampeonatoPontosDto campeonato)
      throws Exception {
    String json = mapper.writeValueAsString(campeonato);

    HttpRequest request =
        HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + "/campeonatoPontos/" + id))
            .header("Content-Type", "application/json")
            .PUT(HttpRequest.BodyPublishers.ofString(json))
            .build();

    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

    if (response.statusCode() == 200) {
      return true; // sucesso
    } else if (response.statusCode() == 404) {
      return false; // não encontrado
    } else {
      throw new RuntimeException(
          "Erro ao atualizar campeonato. Código HTTP: " + response.statusCode());
    }
  }

  public static boolean deleteCampeonatoPontos(Long id) throws Exception {
    HttpRequest request =
        HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + "/campeonatoPontos/" + id))
            .DELETE()
            .build();

    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

    if (response.statusCode() == 204) {
      return true; // sucesso
    } else if (response.statusCode() == 404) {
      return false; // não encontrado
    } else {
      throw new RuntimeException(
          "Erro ao apagar campeonato. Código HTTP: " + response.statusCode());
    }
  }
}
