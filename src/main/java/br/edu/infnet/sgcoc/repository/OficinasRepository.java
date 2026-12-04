package br.edu.infnet.sgcoc.repository;

import br.edu.infnet.sgcoc.models.Oficina;

import java.util.List;

public interface OficinasRepository {
  List<Oficina> getall();
  Oficina getById(int id);
  Oficina insert(Oficina oficina);
  Oficina alter(int id, Oficina oficina);
  Oficina update(Oficina oficina);
  Oficina removeById(int id);
}
