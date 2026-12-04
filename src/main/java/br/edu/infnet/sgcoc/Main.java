package br.edu.infnet.sgcoc;

import io.javalin.Javalin;

public class Main {

  public static final int PORT = 8080;

  static Javalin create() {

    return Javalin.create(config -> {
      config.routes.get("/", ctx -> {
        ctx.result("Hello World!");
        ctx.status(200);
      });
    });
  }

  static void main() {
    create().start(PORT);
  }
}
