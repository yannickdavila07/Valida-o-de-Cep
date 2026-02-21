import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Endereco {
    private String cep;
    private String localidade;
    private String estado;
    private String logradouro;

    public Endereco(CepViaCep meuCep) {
        this.cep = meuCep.cep();
        this.localidade = meuCep.localidade();
        this.estado = meuCep.estado();
        this.logradouro = meuCep.logradouro();
    }

    public Endereco() {
        return;
    }

    public Endereco buscarEndereco(String cep){
        String endereco = "https://viacep.com.br/ws/"+ cep.replace("-", "") + "/json/";
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(endereco))
                .build();
        try {
            HttpResponse<String> response = HttpClient.newHttpClient()
                    .send(request, HttpResponse.BodyHandlers.ofString());
            return new Gson().fromJson(response.body(), Endereco.class);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException("Nao consegui obter o endereco apartir desse cep...");
        }


    }

    @Override
    public String toString() {
        return "(Cep: " + cep + ";" + " Logradouro: " + logradouro + ";" + " Cidade: " + localidade + ";" + " Estado: " + estado + ")";
    }
}
