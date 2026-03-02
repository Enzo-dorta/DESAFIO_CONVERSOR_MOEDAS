package com.example.conversor_moedas.convert;

import com.example.conversor_moedas.conection.ConectionAPI;
import com.example.conversor_moedas.conection.ConversaoResponse;
import com.example.conversor_moedas.types.CoinType;
import org.springframework.beans.factory.annotation.Value;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;


public class Convert extends ConectionAPI {

    private CoinType coin1;
    private CoinType coin2;
    public double value;

    public Convert() throws IOException, InterruptedException {
    }

    public CoinType getCoin1() {
        return coin1;
    }

    public void setCoin1(CoinType coin1) {
        this.coin1 = coin1;
    }

    public CoinType getCoin2() {
        return coin2;
    }

    public void setCoin2(CoinType coin2) {
        this.coin2 = coin2;
    }



    public void converter() {
        try {
            String apiKey = "b89bf3207ac67ab0a0633c8d";
            String urlBase = "https://v6.exchangerate-api.com/v6/" + apiKey + "/pair";
            String endereco = urlBase + "/" + getCoin1() + "/" + getCoin2() + "/" + value;

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder().uri(URI.create(endereco)).build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                System.out.println("Erro na API! Status: " + response.statusCode());
                System.out.println("Resposta do servidor: " + response.body());
                return;
            }

            ObjectMapper mapper = new ObjectMapper();
            ConversaoResponse dados = mapper.readValue(response.body(), ConversaoResponse.class);

            System.out.println("\n--- RESULTADO DA CONVERSÃO ---");
            System.out.printf("Valor original: %.2f %s%n", value, dados.base_code());
            System.out.printf("Taxa de câmbio: %.4f%n", dados.conversion_rate());
            System.out.printf("VALOR CONVERTIDO: %.2f %s%n", dados.conversion_result(), dados.target_code());
            System.out.println("------------------------------\n");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
