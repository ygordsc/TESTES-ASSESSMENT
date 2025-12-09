package org.infnet.testesassessment.ViaCEP.client;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.infnet.testesassessment.ViaCEP.domain.Endereco;

import java.io.IOException;
import java.lang.reflect.Type;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Objects;


public class ViaCepClient {

    public Endereco buscarCep(String cep) throws IOException {
        validarTamanhoDoCep(cep);
        String url = "https://viacep.com.br/ws/" + cep + "/json/";

        try (CloseableHttpClient httpclient = HttpClients.createDefault()) {
            HttpGet httpget = new HttpGet(url);

            try (CloseableHttpResponse response = httpclient.execute(httpget)) {
                verificarErroNaPagina(response);
                String jsonString = EntityUtils.toString(response.getEntity());
                verificarSeCepExiste(jsonString);
                return new Gson().fromJson(jsonString, Endereco.class);
            }
        }
    }

    public List<Endereco> buscarEndereco(String uf, String cidade, String logradouro) throws IOException {
        validarTamanhoDoEndereco(cidade, logradouro);

        String cidadeEncoded = cidade.replace(" ", "%20");
        String logradouroEncoded = logradouro.replace(" ", "%20");

        String url = "https://viacep.com.br/ws/" + uf + "/" + cidadeEncoded + "/" + logradouroEncoded + "/json/";

        try (CloseableHttpClient httpclient = HttpClients.createDefault()) {
            HttpGet httpget = new HttpGet(url);

            try (CloseableHttpResponse response = httpclient.execute(httpget)) {
                verificarErroNaPagina(response);
                String jsonString = EntityUtils.toString(response.getEntity());
                Type listaEnderecoType = new TypeToken<List<Endereco>>(){}.getType();
                return new Gson().fromJson(jsonString, listaEnderecoType);
            }
        }
    }

    private void validarTamanhoDoCep(String cep) {
        if (cep.length() != 8) {
            throw new IllegalArgumentException("O CEP deve conter 8 digitos");
        }
    }

    private void verificarErroNaPagina(CloseableHttpResponse response) throws IOException {
        int statusCode = response.getStatusLine().getStatusCode();
        if (statusCode != 200) {
            throw new IOException("Erro na página: " + statusCode);
        }
    }

    private void verificarSeCepExiste(String jsonString) {
        if (jsonString.contains("\"erro\": \"true\"")) {
            throw new IllegalArgumentException("CEP não existente");
        }
    }

    private void validarTamanhoDoEndereco(String cidade, String logradouro) {
        if (cidade.length() < 3 || logradouro.length() < 3) {
            throw new IllegalArgumentException("A cidade e o logradouro devem conter ao menos 3 dígitos");
        }
    }
}
