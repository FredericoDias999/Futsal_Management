package pt.ul.fc.di.css.javafxexample.api;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.fasterxml.jackson.databind.ObjectMapper;

import pt.ul.fc.di.css.javafxexample.dto.ArbitroDto;
import pt.ul.fc.di.css.javafxexample.dto.JogadorDto;
import pt.ul.fc.di.css.javafxexample.dto.UtilizadorDto;

public class ApiClient {

    private static final String BASE_URL = "http://localhost:8080/api/";
    private static final HttpClient client = HttpClient.newHttpClient();
    private static final ObjectMapper mapper = new ObjectMapper();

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
                .uri(URI.create(BASE_URL + "/utilizadores/" + nif))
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

/*

    public static void createCustomer(CustomerDto customer) throws Exception {
        String json = mapper.writeValueAsString(customer);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/customers"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200 && response.statusCode() != 201) {
            throw new RuntimeException("Failed to create customer. HTTP code: " + response.statusCode());
        }
    }

    public static List<CustomerDto> getAllCustomers() throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/customers"))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new RuntimeException("Failed to get customers. HTTP code: " + response.statusCode());
        }

        return mapper.readValue(response.body(), new TypeReference<List<CustomerDto>>() {
        });
    }

    public static List<SaleProductDto> getProductByVat(String vat) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/sales/products/" + vat))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new RuntimeException("Failed to get sales. HTTP code: " + response.statusCode());
        }

        return mapper.readValue(response.body(), new TypeReference<List<SaleProductDto>>() {
        });
    }

    public static void createSale(String vat) throws Exception {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/sales/create"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(vat))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 201 && response.statusCode() != 200) {
            throw new RuntimeException("Failed to create sale. HTTP code: " + response.statusCode());
        }
    }

    // ADD PRODUCT
    public static void addProduct(ProductDto product) throws Exception {
        // implement me
    }
*/
}
