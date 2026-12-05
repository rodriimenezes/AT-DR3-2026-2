package br.edu.infnet.sgcoc.client;

import br.edu.infnet.sgcoc.models.Oficina;

public class OficinaClientMain {

  private static final String API_URL = "http://localhost:8080/oficinas";

  static void main() {
    OficinaHttpClient client = new OficinaHttpClient(API_URL);

    try {
      Oficina oficina = new Oficina(
          "Oficina de Cerâmica Artesanal",
          "Beatriz Nogueira",
          "2026-12-28",
          "Artesanato",
          "Ateliê 02 - Centro Cultural",
          "Modelagem manual e esmaltação básica para iniciantes.",
          14,
          60.00,
          "INSCRICOES_ABERTAS"
      );
      Oficina createdOficina = client.create(oficina);
      int createdId = createdOficina.getId();

      client.getAll();

      client.getById(createdId);

      Oficina updatedOficina = new Oficina(
          createdId,
          "Oficina de Cerâmica Artesanal - Turma Extra",
          "Beatriz Nogueira",
          "2026-12-29",
          "Artesanato",
          "Ateliê 01 - Centro Cultural",
          "Modelagem manual, torno e esmaltação básica.",
          14,
          75.00,
          "ULTIMAS_VAGAS"
      );

      client.update(createdId, updatedOficina);

      client.delete(createdId);

    } catch (Exception e) {
      System.err.println("Erro ao executar fluxo do cliente: " + e.getMessage());
    }
  }
}
