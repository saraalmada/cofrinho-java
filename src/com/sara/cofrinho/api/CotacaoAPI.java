package com.sara.cofrinho.api;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class CotacaoAPI {
	public static double getCotacao(String moeda) {
        try {
            String urlString = "https://economia.awesomeapi.com.br/json/last/" + moeda + "-BRL";
            URL url = new URL(urlString);

            HttpURLConnection conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("GET");

            BufferedReader leitor = new BufferedReader(new InputStreamReader(conexao.getInputStream()));
            StringBuilder resposta = new StringBuilder();
            String linha;

            while ((linha = leitor.readLine()) != null) {
                resposta.append(linha);
            }

            leitor.close();

            String json = resposta.toString();

            int pos = json.indexOf("\"bid\":\"") + 7;
            int fim = json.indexOf("\"", pos);

            return Double.parseDouble(json.substring(pos, fim));

        } catch (Exception e) {
            System.out.println("Erro ao buscar cotação. Usando 0.");
            return 0;
        }
    }
}
