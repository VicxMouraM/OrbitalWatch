package br.com.fiap3esa.orbitalwatch.service;

import br.com.fiap3esa.orbitalwatch.domain.clima.DadosClima;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class ClimaService {

    @Value("${openweathermap.api.key}")
    private String apiKey;

    @Value("${openweathermap.api.url}")
    private String apiUrl;

    private final RestTemplate restTemplate;

    public ClimaService() {
        this.restTemplate = new RestTemplate();
    }

    @SuppressWarnings("unchecked")
    public DadosClima consultarClimaPorCidade(String cidade) {
        try {
            String url = String.format("%s/weather?q=%s&appid=%s&units=metric&lang=pt_br",
                    apiUrl, cidade, apiKey);

            Map<String, Object> response = restTemplate.getForObject(url, Map.class);

            if (response == null) {
                throw new RestClientException("Resposta vazia da API de clima.");
            }

            Map<String, Object> main = (Map<String, Object>) response.get("main");
            Map<String, Object> wind = (Map<String, Object>) response.get("wind");
            Map<String, Object> sys = (Map<String, Object>) response.get("sys");
            List<Map<String, Object>> weather = (List<Map<String, Object>>) response.get("weather");

            double temperatura = ((Number) main.get("temp")).doubleValue();
            double umidade = ((Number) main.get("humidity")).doubleValue();
            double vento = ((Number) wind.get("speed")).doubleValue();
            String descricao = (String) weather.get(0).get("description");
            String pais = (String) sys.get("country");

            return new DadosClima(cidade, pais, temperatura, umidade, vento, descricao, LocalDateTime.now());

        } catch (RestClientException e) {
            throw new RuntimeException("Erro ao consultar API de clima para a cidade '" + cidade + "': " + e.getMessage());
        }
    }
}
