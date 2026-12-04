package br.edu.infnet.sgcoc.models;

import java.util.Date;
import java.util.UUID;

public class Oficina {
  private final UUID id;
  private String nome;
  private String instrutor;
  private Date data_realizacao;
  private String categoria;
  private String local;
  private String descricao;
  private int classificacao_etaria;
  private double valor_inscricao;
  private String status;

  public Oficina() {
    this.id = UUID.randomUUID();
  }

}
