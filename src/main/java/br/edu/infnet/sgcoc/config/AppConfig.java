package br.edu.infnet.sgcoc.config;

import br.edu.infnet.sgcoc.controllers.OficinasController;
import br.edu.infnet.sgcoc.repository.OficinasRepository;
import io.javalin.Javalin;
import io.javalin.openapi.plugin.OpenApiPlugin;
import io.javalin.openapi.plugin.swagger.SwaggerPlugin;

import static io.javalin.apibuilder.ApiBuilder.*;
import static io.javalin.apibuilder.ApiBuilder.delete;
import static io.javalin.apibuilder.ApiBuilder.get;
import static io.javalin.apibuilder.ApiBuilder.path;
import static io.javalin.apibuilder.ApiBuilder.put;

public class AppConfig {
  public static Javalin create(OficinasRepository oficinasRepository) {
    return Javalin.create(config -> {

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

      OficinasController oficinasController = new OficinasController(oficinasRepository);

      config.routes.apiBuilder(() -> {
        path("oficinas", () -> {
          get(oficinasController::getAll);
          post(oficinasController::insert);
          path("{id}", () -> {
            get(oficinasController::getById);
            put(oficinasController::alter);
            delete(oficinasController::delete);
          });
        });
      });
    });
  }
}
