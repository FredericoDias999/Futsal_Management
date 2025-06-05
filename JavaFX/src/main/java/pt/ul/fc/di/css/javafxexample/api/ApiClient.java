package pt.ul.fc.di.css.javafxexample.api;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import pt.ul.fc.di.css.javafxexample.dto.ArbitroDto;
import pt.ul.fc.di.css.javafxexample.dto.EquipaDto;
import pt.ul.fc.di.css.javafxexample.dto.JogadorDto;
import pt.ul.fc.di.css.javafxexample.dto.JogoDto;
import pt.ul.fc.di.css.javafxexample.dto.UtilizadorDto;
import pt.ul.fc.di.css.javafxexample.models.ResultadoJogo;


public class ApiClient {

    private static final String BASE_URL = "http://localhost:8080/api";
    private static final HttpClient client = HttpClient.newHttpClient();
    private static final ObjectMapper mapper = new ObjectMapper();


    //UTILIZADOR

    public static void createJogador(JogadorDto jogador) throws Exception {
        String json = mapper.writeValueAsString(jogador);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/jogadores"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 201) {
            throw new RuntimeException("Falha ao criar jogador. Código HTTP: " + response.statusCode());
        }
    }

    public static void createArbitro(ArbitroDto arbitro) throws Exception {
        String json = mapper.writeValueAsString(arbitro);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/arbitros"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 201) {
            throw new RuntimeException("Falha ao criar árbitro. Código HTTP: " + response.statusCode());
        }
    }


    public static UtilizadorDto getUtilizadorByNif(String nif) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/utilizadores/nif/" + nif))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            return mapper.readValue(response.body(), UtilizadorDto.class);
        } else if (response.statusCode() == 404) {
            return null;
        } else {
            throw new RuntimeException("Erro ao procurar utilizador. Código HTTP: " + response.statusCode());
        }
    }

    public static List<JogadorDto> getJogadores() throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/jogadores"))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString()); 

        if (response.statusCode() == 200) {
            return mapper.readValue(response.body(), new TypeReference<List<JogadorDto>>() {});
        } else if (response.statusCode() == 404) {
            return null;
        } else {
            throw new RuntimeException("Erro ao procurar jogadores. Código HTTP: " + response.statusCode());
        }
    }

    public static JogadorDto getJogadorById(Long id) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/jogadores/" + id))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            return mapper.readValue(response.body(), JogadorDto.class);
        } else if (response.statusCode() == 404) {
            return null;
        } else {
            throw new RuntimeException("Erro ao procurar jogador. Código HTTP: " + response.statusCode());
        }
    }

    public static boolean updateJogador(Long id, JogadorDto jogador) throws Exception {
        String json = mapper.writeValueAsString(jogador);

        HttpRequest request = HttpRequest.newBuilder()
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
            throw new RuntimeException("Erro ao atualizar jogador. Código HTTP: " + response.statusCode());
        }
    }

    public static boolean deleteJogador(Long id) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/jogadores/" + id))
                .DELETE()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            return true; // sucesso
        } else if (response.statusCode() == 404) {
            return false; // não encontrado
        } else {
            throw new RuntimeException("Erro ao apagar jogador. Código HTTP: " + response.statusCode());
        }
    }


    public static ArbitroDto getArbitroById(Long id) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/arbitros/" + id))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            return mapper.readValue(response.body(), ArbitroDto.class);
        } else if (response.statusCode() == 404) {
            return null;
        } else {
            throw new RuntimeException("Erro ao procurar arbitro. Código HTTP: " + response.statusCode());
        }
    }

    public static boolean updateArbitro(Long id, ArbitroDto arbitro) throws Exception {
        String json = mapper.writeValueAsString(arbitro);

        HttpRequest request = HttpRequest.newBuilder()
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
            throw new RuntimeException("Erro ao atualizar jogador. Código HTTP: " + response.statusCode());
        }
    }

    public static boolean deleteArbitro(Long id) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/arbitros/" + id))
                .DELETE()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            return true; // sucesso
        } else if (response.statusCode() == 404) {
            return false; // não encontrado
        } else {
            throw new RuntimeException("Erro ao apagar jogador. Código HTTP: " + response.statusCode());
        }
    }

    //EQUIPA

    public static List<EquipaDto> getAllEquipas() throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + "/equipas"))
            .GET()
            .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new RuntimeException("Erro ao buscar equipas.");
        }

        return mapper.readValue(response.body(), new TypeReference<List<EquipaDto>>() {});
    }

    public static boolean createEquipa(EquipaDto equipa) throws Exception {
        String json = mapper.writeValueAsString(equipa);

        HttpRequest request = HttpRequest.newBuilder()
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

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/equipas/" + id))
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            return true; // sucesso
        } else if (response.statusCode() == 404) {
            return false; // não encontrado
        } else {
            throw new RuntimeException("Erro ao atualizar jogador. Código HTTP: " + response.statusCode());
        }
    }

    public static boolean deleteEquipa(Long id) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/equipas/" + id))
                .DELETE()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 204) {
            return true; // sucesso
        } else if (response.statusCode() == 404) {
            return false; // não encontrado
        } else {
            throw new RuntimeException("Erro ao apagar equipa. Código HTTP: " + response.statusCode());
        }
    }

    //JOGO

    public static List<JogoDto> getAllJogos() throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + "/jogos"))
            .GET()
            .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new RuntimeException("Erro ao buscar jogos.");
        }

        return mapper.readValue(response.body(), new TypeReference<List<JogoDto>>() {});
    }

    public static boolean  createJogo(JogoDto jogo) throws Exception {
        String json = mapper.writeValueAsString(jogo);

        HttpRequest request = HttpRequest.newBuilder()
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

    public static void submeterResultado(Long jogoId, ResultadoJogo resultado) throws Exception{
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/jogos/" + jogoId + "/resultado/" + resultado))
                .PUT(HttpRequest.BodyPublishers.noBody())
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString()); 
        
    }

    //CAMPEONATO

}
