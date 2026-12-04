package br.edu.infnet.sgcoc.models;

public class Oficina {
  private int id;
  private String nome;
  private String instrutor;
  private String dataRealizacao;
  private String categoria;
  private String local;
  private String descricao;
  private int classificacaoEtaria;
  private double valorInscricao;
  private String status;

  public Oficina() {}

  public Oficina(
      String nome, String instrutor, String dataRealizacao, String categoria,
      String local, String descricao, int classificacaoEtaria, double valorInscricao,
      String status
  ) {
    this.nome = nome;
    this.instrutor = instrutor;
    this.dataRealizacao = dataRealizacao;
    this.categoria = categoria;
    this.local = local;
    this.descricao = descricao;
    this.classificacaoEtaria = classificacaoEtaria;
    this.valorInscricao = valorInscricao;
    this.status = status;
  }

  public Oficina(
      int id, String nome, String instrutor, String dataRealizacao,
      String categoria, String local, String descricao, int classificacaoEtaria,
      double valorInscricao, String status
  ) {
    this.id = id;
    this.nome = nome;
    this.instrutor = instrutor;
    this.dataRealizacao = dataRealizacao;
    this.categoria = categoria;
    this.local = local;
    this.descricao = descricao;
    this.classificacaoEtaria = classificacaoEtaria;
    this.valorInscricao = valorInscricao;
    this.status = status;
  }

  public int getId() {
    return id;
  }

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public String getInstrutor() {
    return instrutor;
  }

  public void setInstrutor(String instrutor) {
    this.instrutor = instrutor;
  }

  public String getDataRealizacao() {
    return dataRealizacao;
  }

  public void setDataRealizacao(String dataRealizacao) {
    this.dataRealizacao = dataRealizacao;
  }

  public String getCategoria() {
    return categoria;
  }

  public void setCategoria(String categoria) {
    this.categoria = categoria;
  }

  public String getLocal() {
    return local;
  }

  public void setLocal(String local) {
    this.local = local;
  }

  public String getDescricao() {
    return descricao;
  }

  public void setDescricao(String descricao) {
    this.descricao = descricao;
  }

  public int getClassificacaoEtaria() {
    return classificacaoEtaria;
  }

  public void setClassificacaoEtaria(int classificacaoEtaria) {
    this.classificacaoEtaria = classificacaoEtaria;
  }

  public double getValorInscricao() {
    return valorInscricao;
  }

  public void setValorInscricao(double valorInscricao) {
    this.valorInscricao = valorInscricao;
  }

  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
    this.status = status;
  }

  public void setId(int id) {
    this.id = id;
  }
}
