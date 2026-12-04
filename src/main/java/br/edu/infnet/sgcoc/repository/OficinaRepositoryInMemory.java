package br.edu.infnet.sgcoc.repository;

import br.edu.infnet.sgcoc.models.Oficina;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class OficinaRepositoryInMemory implements OficinasRepository {

  List<Oficina> oficinas = new ArrayList<>();
  int id = 0;

  @Override
  public List<Oficina> getall() {
    if  (oficinas.isEmpty()) {
      throw new NoSuchElementException();
    }
    return oficinas;
  }

  @Override
  public Oficina getById(int id) {
    for(Oficina oficina : oficinas) {
      if(oficina.getId() == id) {
        return oficina;
      }
    }
    throw new NoSuchElementException();
  }

  @Override
  public Oficina insert(Oficina oficina) {
    if (
        oficina.getNome().isEmpty() ||
        oficina.getNome() == null ||
        oficina.getValorInscricao() < 0
    ) {
      throw new IllegalArgumentException();
    }

    oficina.setId(++id);
    oficinas.add(oficina);
    return oficina;
  }

  @Override
  public Oficina alter(int id, Oficina oficina) {
    for(int i = 0; i < oficinas.size(); i++) {
      Oficina oficinaAntiga = oficinas.get(i);
      if(oficinaAntiga.getId() == id) {
        oficinas.remove(i);
        oficina.setId(oficinaAntiga.getId());
        oficinas.add(i, oficina);
        return oficina;
      }
    }
    throw new NoSuchElementException();
  }

  @Override
  public Oficina update(Oficina oficina) {
    return null;
  }

  @Override
  public Oficina removeById(int id) {
    for(int i = 0; i < oficinas.size(); i++) {
      Oficina oficina = oficinas.get(i);
      if(oficina.getId() == id) {
        oficinas.remove(i);
        return oficina;
      }
    }
    throw new NoSuchElementException();
  }
}
