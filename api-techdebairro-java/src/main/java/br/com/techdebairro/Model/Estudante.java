package br.com.techdebairro.Model;

public class Estudante {
    private int idEstudante;
    private String nomeEstudante;
    private String cpf;
    private String grauEscolaridade;
    private String telefone;
    private String email;
    private String senha;
    private Endereco endereco;

    public Estudante(int idEstudante, String nomeEstudante, String cpf, String grauEscolaridade, String telefone, String email, String senha, Endereco endereco) {
        this.idEstudante = idEstudante;
        this.nomeEstudante = nomeEstudante;
        this.cpf = cpf;
        this.grauEscolaridade = grauEscolaridade;
        this.telefone = telefone;
        this.email = email;
        this.senha = senha;
        this.endereco = endereco;
    }

    public int getIdEstudante() {
        return idEstudante;
    }

    public void setIdEstudante(int idEstudante) {
        this.idEstudante = idEstudante;
    }

    public String getNomeEstudante() {
        return nomeEstudante;
    }

    public void setNomeEstudante(String nomeEstudante) {
        this.nomeEstudante = nomeEstudante;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getGrauEscolaridade() {
        return grauEscolaridade;
    }

    public void setGrauEscolaridade(String grauEscolaridade) {
        this.grauEscolaridade = grauEscolaridade;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }
}
