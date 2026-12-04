/*
* TODO: GET que deve buscar um item pelo seu identificador principal e retornar os dados em JSON. Caso não exista, retorne o status 404 Not Found.
* TODO: PUT que recebe o identificador do registro na URL e os novos dados no corpo da requisição (JSON com as propriedades atualizadas do item). O endpoint deve atualizar a estrutura em memória e retornar o status 200 OK em caso de sucesso.
* TODO: DELETE que receba um identificador e remova os dados da estrutura em memória. Retorne o status 204 No Content após a remoção com sucesso.
*/

package br.edu.infnet.sgcoc;

import br.edu.infnet.sgcoc.controllers.OficinasController;
import br.edu.infnet.sgcoc.repository.OficinaRepositoryInMemory;
import br.edu.infnet.sgcoc.repository.OficinasRepository;
import io.javalin.Javalin;
import io.javalin.openapi.plugin.OpenApiPlugin;
import io.javalin.openapi.plugin.swagger.SwaggerPlugin;

import static io.javalin.apibuilder.ApiBuilder.*;

public class Main {

  public static final int PORT = 8080;

  static Javalin create(
      OficinasRepository oficinasRepository
  ) {

    Javalin app = Javalin.create(config -> {

      config.registerPlugin(
          new OpenApiPlugin((openApiConfig) -> {
            openApiConfig.withDefinitionConfiguration((version, builder) -> {
              builder.info(info -> {
                info.title("API Gestão de Catálogo de oficinas culturais.");
              });
            });
          })
      );

      config.registerPlugin(
          new SwaggerPlugin((swaggerConfig) -> {
            swaggerConfig.uiPath = "/docs";
          })
      );

      OficinasController oficinasCTT = new OficinasController(oficinasRepository);

      config.routes.apiBuilder(() -> {
        path("oficinas", () -> {
          get(oficinasCTT::getAll);
          post(oficinasCTT::insert);
        });
      });
    });

    return app;
  }

  static void main() {
    create(
        new OficinaRepositoryInMemory()
    ).start(PORT);
  }
}
