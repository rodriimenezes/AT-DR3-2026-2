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
      summary = "Consultar a lista de oficinas cadastradas.",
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
      path = "/oficinas/{id}",
      methods = HttpMethod.GET,
      summary = "Consultar uma única oficina pelo seu ID.",
      pathParams = {
          @OpenApiParam(
              name = "id",
              type = Integer.class,
              description = "ID da oficina."
          )
      },
      responses = {
          @OpenApiResponse(
              status = "200",
              description = "Oficina consultada com sucesso."
          ),
          @OpenApiResponse(
              status = "404",
              description = "Oficina não encontrada."
          )
      }
  )
  public void getById(Context ctx) {
    try {
      int id = Integer.parseInt(ctx.pathParam("id"));
      Oficina oficina = oficinasRepository.getById(id);
      ctx.json(oficina);
    } catch(NoSuchElementException e) {
      ctx.status(404);
    }
  }

  @OpenApi(
      path = "/oficinas",
      methods = HttpMethod.POST,
      summary = "Inserir uma nova oficina.",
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

  @OpenApi(
      path = "/oficinas/{id}",
      methods = HttpMethod.PUT,
      summary = "Alterar os dados da oficina desejada.",
      pathParams = {
          @OpenApiParam(
              name = "id",
              type = Integer.class,
              description = "ID da oficina."
          )
      },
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
              status = "200",
              description = "Oficina alterada com sucesso."
          ),
          @OpenApiResponse(
              status = "404",
              description = "Erro ao alterar oficina."
          )
      }
  )
  public void alter(Context ctx){
    try {
      int id = Integer.parseInt(ctx.pathParam("id"));
      Oficina oficinaNova = ctx.bodyAsClass(Oficina.class);
      Oficina oficinaAlterada = oficinasRepository.alter(id, oficinaNova);
      ctx.status(200).json(oficinaAlterada);
    } catch (NoSuchElementException e) {
      ctx.status(400);
    }
  }

  @OpenApi(
      path = "/oficinas/{id}",
      methods = HttpMethod.DELETE,
      summary = "Deletar uma oficina.",
      pathParams = {
          @OpenApiParam(
              name = "id",
              type = Integer.class,
              description = "ID da oficina."
          )
      },
      responses = {
          @OpenApiResponse(
              status = "204",
              description = "Oficina deletada com sucesso."
          ),
          @OpenApiResponse(
              status = "400",
              description = "Erro ao deletar oficina."
          )
      }
  )
  public void delete(Context ctx){
    try {
      int id = Integer.parseInt(ctx.pathParam("id"));
      Oficina oficinaRemovida = oficinasRepository.removeById(id);
      ctx.status(204).json(oficinaRemovida);
    } catch(NoSuchElementException e) {
      ctx.status(400);
    }
  }
}
