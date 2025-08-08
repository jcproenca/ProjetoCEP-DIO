package dio.projeto_spring.client;


import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import dio.projeto_spring.model.*;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

@Component
public class ViaCepClient {

    public Endereco buscarEnderecoPorCep(String cep) {
        try {
            String url = "https://viacep.com.br/ws/" + cep + "/json/";
            HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
            connection.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream())); // muito mais eficiente para leitura de dados provenientes do viacep
            StringBuilder resposta = new StringBuilder(); // string builder é melhor nesse caso porquwe é mais mutável e serve perfeitamente pro contexto de consumo de dados da api do viacep
            String linha;
            while ((linha = reader.readLine()) != null) {
                resposta.append(linha);
            }
            reader.close();
            ObjectMapper mapper = new ObjectMapper();
            Map<String, String> dados = mapper.readValue(resposta.toString(), new TypeReference<>() {});

            Endereco endereco = new Endereco();
            endereco.setCep(dados.get("cep"));
            endereco.setLogradouro(dados.get("logradouro"));
            endereco.setComplemento(dados.get("complemento"));
            endereco.setUnidade(dados.get("unidade"));
            endereco.setBairro(dados.get("bairro"));
            endereco.setLocalidade(dados.get("localidade"));
            endereco.setUf(dados.get("uf"));
            endereco.setEstado(dados.get("estado"));
            endereco.setRegiao(dados.get("regiao"));
            endereco.setIbge(dados.get("ibge"));
            endereco.setGia(dados.get("gia"));
            endereco.setDdd(dados.get("ddd"));
            endereco.setSiafi(dados.get("siafi"));
            return endereco;
        } catch (Exception e) {
            throw new RuntimeException("não foi possivel consultar o viaCep: " + e.getMessage());
        }
    }
}

