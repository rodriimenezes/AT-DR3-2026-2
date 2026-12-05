/*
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

  public static Javalin create(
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
          path("{id}", () -> {
            get(oficinasCTT::getById);
            put(oficinasCTT::alter);
            delete(oficinasCTT::delete);
          });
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
