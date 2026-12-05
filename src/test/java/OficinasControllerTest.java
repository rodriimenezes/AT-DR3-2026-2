import br.edu.infnet.sgcoc.config.AppConfig;
import br.edu.infnet.sgcoc.models.Oficina;
import br.edu.infnet.sgcoc.repository.OficinaRepositoryInMemory;
import br.edu.infnet.sgcoc.repository.OficinasRepository;

import com.fasterxml.jackson.databind.ObjectMapper;

import io.javalin.Javalin;
import io.javalin.testtools.JavalinTest;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class OficinasControllerTest {

  private final String BASE_PATH = "/oficinas/";
  private Javalin app;
  private ObjectMapper mapper;

  @BeforeEach
  public void setUp() {
    OficinasRepository oficinasRepository = new  OficinaRepositoryInMemory();
    app = AppConfig.create(oficinasRepository);
    mapper = new ObjectMapper();
  }

  @Test
  public void shouldReturnNoContentStatusWhenGettingAllOficinas() {
    JavalinTest.test(app, (_, client) -> {
      var response = client.get(BASE_PATH);
      assertEquals(204, response.code());
    });
  }

  @Test
  public void shouldReturnNotFoundStatusWhenSearchingForOficinaById() {
    int nonExistentId = -1;

    JavalinTest.test(app, (_, client) -> {
      var response = client.get(BASE_PATH + nonExistentId);
      assertEquals(404, response.code());
    });
  }

  @Test
  public void shouldReturnNotFoundStatusWhenTryingToAlterOficinaById() throws Exception {
    int nonExistentId = -1;
    Oficina newOficina = OficinasTestData.createValidOficina();
    String requestBody = OficinasTestData.toJSON(newOficina);

    JavalinTest.test(app, (_, client) -> {
      var response = client.put(BASE_PATH + nonExistentId, requestBody);
      assertEquals(404, response.code());
    });
  }

  @Test
  public void shouldReturnNotFoundStatusWhenTryingToDeleteOficinaById() {
    int nonExistentId = -1;

    JavalinTest.test(app, (_, client) -> {
      var response = client.delete(BASE_PATH + nonExistentId);
      assertEquals(404, response.code());
    });
  }

  @Test
  public void shouldReturnCreatedStatusWhenPostingANewOficina() throws Exception {
    Oficina newOficina = OficinasTestData.createValidOficina();
    String requestBody = OficinasTestData.toJSON(newOficina);

    JavalinTest.test(app, (_, client) -> {
      var response = client.post(BASE_PATH, requestBody);

      assertEquals(201, response.code());

      Oficina createdOficina = mapper.readValue(response.body().string(), Oficina.class);
      assertTrue(createdOficina.getId() > 0);
    });
  }

  @Test
  public void shouldReturnOKStatusWhenGettingAllOficinas() throws Exception {
    Oficina newOficina = OficinasTestData.createValidOficina();
    String requestBody = OficinasTestData.toJSON(newOficina);

    JavalinTest.test(app, (_, client) -> {
      var createResponse = client.post(BASE_PATH, requestBody);
      assertEquals(201, createResponse.code());

      var response = client.get(BASE_PATH);

      assertEquals(200, response.code());
      assertNotNull(response.body());
      String responseBody = response.body().string();
      assertTrue(responseBody.contains(newOficina.getNome()));
    });
  }

  @Test
  public void shouldReturnNoContentStatusWhenDeletingOficinaById() throws Exception {
    Oficina newOficina = OficinasTestData.createValidOficina();
    String requestBody = OficinasTestData.toJSON(newOficina);

    JavalinTest.test(app, (_, client) -> {
      var createResponse = client.post(BASE_PATH, requestBody);
      assertEquals(201, createResponse.code());
      Oficina createdOficina = mapper.readValue(createResponse.body().string(), Oficina.class);

      var deleteResponse = client.delete(BASE_PATH + createdOficina.getId());

      assertEquals(204, deleteResponse.code());
      var searchResponse = client.get(BASE_PATH + createdOficina.getId());
      assertEquals(404, searchResponse.code());
    });
  }

  @Test
  public void shouldReturnOKStatusWhenAlteringOficinaById() throws Exception {
    Oficina newOficina = OficinasTestData.createValidOficina();
    String requestBody = OficinasTestData.toJSON(newOficina);

    JavalinTest.test(app, (_, client) -> {
      var createResponse = client.post(BASE_PATH, requestBody);
      assertEquals(201, createResponse.code());

      Oficina alteredOficina = mapper.readValue(createResponse.body().string(), Oficina.class);
      alteredOficina.setNome("alterado");

      var putResponse = client.put(BASE_PATH + alteredOficina.getId(), OficinasTestData.toJSON(alteredOficina));
      assertEquals(200, putResponse.code());

      var searchResponse = client.get(BASE_PATH + alteredOficina.getId());
      assertTrue(searchResponse.body().string().contains("alterado"));
    });
  }

  @Test
  public void shouldReturnBadRequestStatusWhenTryingToPostOficinaWithEmptyName()  throws Exception {
    Oficina newOficina = OficinasTestData.createOficinaEmptyName();
    String requestBody = OficinasTestData.toJSON(newOficina);

    JavalinTest.test(app, (_, client) -> {
      var response = client.post(BASE_PATH, requestBody);
      assertEquals(400, response.code());
    });
  }

  @Test
  public void shouldReturnBadRequestStatusWhenTryingToPostOficinaWithNegativePrice()  throws Exception {
    Oficina newOficina = OficinasTestData.createOficinaNegativePrice();
    String requestBody = OficinasTestData.toJSON(newOficina);

    JavalinTest.test(app, (_, client) -> {
      var response = client.post(BASE_PATH, requestBody);
      assertEquals(400, response.code());
    });
  }

}
