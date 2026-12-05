package br.edu.infnet.sgcoc;

import br.edu.infnet.sgcoc.config.AppConfig;
import br.edu.infnet.sgcoc.repository.OficinaRepositoryInMemory;

public class Main {

  public static final int PORT = 8080;

  static void main() {
    AppConfig.create(
        new OficinaRepositoryInMemory()
    ).start(PORT);
  }
}
