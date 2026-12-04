package br.edu.infnet.sgcoc.controllers;

import br.edu.infnet.sgcoc.models.Oficina;
import br.edu.infnet.sgcoc.repository.OficinasRepository;
import io.javalin.http.Context;
import io.javalin.openapi.*;

import java.util.List;
import java.util.NoSuchElementException;

public class OficinasController {

  OficinasRepository oficinasRepository;

  public OficinasController(OficinasRepository oficinasRepository) {
    this.oficinasRepository = oficinasRepository;
  }

  @OpenApi(
      path = "/oficinas",
      methods = HttpMethod.GET,
      description = "Consultar a lista de oficinas cadastradas.",
      responses = {
          @OpenApiResponse(
              status = "204",
              description = "Nenhuma oficina cadastrada."
          ),
          @OpenApiResponse(
              status = "200",
              description = "Lista de oficinas consultada com sucesso."
          ),
          @OpenApiResponse(
              status = "401",
              description = "Usuário não possui permissão de acessar o recurso."
          )
      }
  )
  public void getAll(Context ctx) {
    try {
      List<Oficina> oficinas = this.oficinasRepository.getall();
      ctx.json(oficinas);
    } catch(NoSuchElementException e) {
      ctx.status(204);
    }
  }

  @OpenApi(
      path = "/oficinas",
      methods = HttpMethod.POST,
      description = "Inserir uma nova oficina.",
      requestBody = @OpenApiRequestBody(
          description = "Dados da nova oficina para cadastro.",
          content = {
              @OpenApiContent(
                  type = "Oficina",
                  from = Oficina.class
              )
          }
      ),
      responses = {
          @OpenApiResponse(
              status = "201",
              description = "Oficina inserida com sucesso."
          ),
          @OpenApiResponse(
              status = "400",
              description = "Erro ao inserir oficina. Problemas com o corpo da requisição."
          )
      }
  )
  public void insert(Context ctx) {
    try {
      Oficina oficina = ctx.bodyAsClass(Oficina.class);
      Oficina oficinaInserida = oficinasRepository.insert(oficina);
      ctx.status(201).json(oficinaInserida);
    } catch(IllegalArgumentException e) {
      ctx.status(400);
    }
  }
}
