package br.edu.infnet.sgcoc.client;

import br.edu.infnet.sgcoc.models.Oficina;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class OficinaHttpClient {
  private final String baseUrl;
  private final ObjectMapper mapper;

  public OficinaHttpClient(String baseUrl) {
    this.baseUrl = baseUrl;
    this.mapper = new ObjectMapper();
  }

  public Oficina create(Oficina oficina) throws IOException {
    HttpURLConnection connection = openConnection(baseUrl, "POST");
    connection.setRequestProperty("Content-Type", "application/json: charset=UTF-8");
    connection.setRequestProperty("Accept", "application/json");
    connection.setDoOutput(true);

    String jsonPayLoad = mapper.writeValueAsString(oficina);
    writeRequestBody(connection, jsonPayLoad);

    int statusCode = connection.getResponseCode();
    String responseBody = readResponseBody(connection);
    connection.disconnect();

    printResponse("POST " + baseUrl,  statusCode, responseBody);

    if (statusCode == HttpURLConnection.HTTP_CREATED) {
      if (!responseBody.isBlank()) {
        return mapper.readValue(responseBody, Oficina.class);
      }

      oficina.setId(1);
      return oficina;
    }
    throw new RuntimeException("Falha ao criar oficina. Status code: " + statusCode);
  }

  public void getAll() throws IOException {
    HttpURLConnection connection = openConnection(baseUrl, "GET");
    connection.setRequestProperty("Accept", "application/json");

    int statusCode = connection.getResponseCode();
    String responseBody = readResponseBody(connection);
    connection.disconnect();

    printResponse("GET " + baseUrl, statusCode, responseBody);
  }

  public void getById(int id) throws IOException {
    String endpoint = baseUrl + "/" + id;
    HttpURLConnection connection = openConnection(endpoint, "GET");
    connection.setRequestProperty("Accept", "application/json");

    int statusCode = connection.getResponseCode();
    String responseBody = readResponseBody(connection);
    connection.disconnect();

    printResponse("GET " + endpoint, statusCode, responseBody);
  }

  public void update(int id, Oficina newOficina) throws IOException {
    String endpoint = baseUrl + "/" + id;
    HttpURLConnection connection = openConnection(endpoint, "PUT");
    connection.setRequestProperty("Content-Type", "application/json");
    connection.setRequestProperty("Accept", "application/json");
    connection.setDoOutput(true);

    String jsonPayLoad = mapper.writeValueAsString(newOficina);
    writeRequestBody(connection, jsonPayLoad);

    int statusCode = connection.getResponseCode();
    String responseBody = readResponseBody(connection);
    connection.disconnect();

    printResponse("PUT " + endpoint, statusCode, responseBody);
  }

  public void delete(int id) throws IOException {
    String endpoint = baseUrl + "/" + id;
    HttpURLConnection connection = openConnection(endpoint, "DELETE");

    int statusCode = connection.getResponseCode();
    String responseBody = readResponseBody(connection);
    connection.disconnect();

    printResponse("DELETE " + endpoint, statusCode, responseBody);
  }

  private HttpURLConnection openConnection(String endpoint, String method) throws IOException {
    URL url = URI.create(endpoint).toURL();
    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
    connection.setRequestMethod(method);
    return connection;
  }

  private void writeRequestBody(HttpURLConnection connection, String json) throws IOException {
    try (OutputStream os = connection.getOutputStream()) {
      byte[] input = json.getBytes(StandardCharsets.UTF_8);
      os.write(input, 0,  input.length);
    }
  }

  private String readResponseBody(HttpURLConnection connection) throws IOException {
    InputStream inputStream = (connection.getResponseCode() >= HttpURLConnection.HTTP_BAD_REQUEST)
        ? connection.getErrorStream() : connection.getInputStream();

    if(inputStream == null) {
      return "";
    }

    try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
      StringBuilder response = new StringBuilder();
      String line;
      while ((line = reader.readLine()) != null) {
        response.append(line);
      }
      return response.toString();
    }
  }

  private void printResponse(String request, int statusCode, String responseBody) {
    System.out.println("=======================================================");
    System.out.println("Requisição: " + request);
    System.out.println("Status HTTP: " + statusCode);
    System.out.println("Resposta: " + (responseBody.isEmpty() ? "(sem corpo na resposta)" : responseBody));
    System.out.println("=======================================================\n");
  }
}
