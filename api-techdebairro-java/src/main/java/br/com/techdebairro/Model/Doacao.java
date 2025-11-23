package br.com.techdebairro.Model;

public class Doacao {
    private int idDoacao;
    private String nomeDoador;
    private String tipoDoador;
    private String contatoDoador;
    private Equipamento equipamento;

    public Doacao(int idDoacao, String nomeDoador, String tipoDoador, String contatoDoador, Equipamento equipamento) {
        this.idDoacao = idDoacao;
        this.nomeDoador = nomeDoador;
        this.tipoDoador = tipoDoador;
        this.contatoDoador = contatoDoador;
        this.equipamento = equipamento;
    }

    public int getIdDoacao() {
        return idDoacao;
    }

    public void setIdDoacao(int idDoacao) {
        this.idDoacao = idDoacao;
    }

    public String getNomeDoador() {
        return nomeDoador;
    }

    public void setNomeDoador(String nomeDoador) {
        this.nomeDoador = nomeDoador;
    }

    public String getTipoDoador() {
        return tipoDoador;
    }

    public void setTipoDoador(String tipoDoador) {
        this.tipoDoador = tipoDoador;
    }

    public String getContatoDoador() {
        return contatoDoador;
    }

    public void setContatoDoador(String contatoDoador) {
        this.contatoDoador = contatoDoador;
    }

    public Equipamento getEquipamento() {
        return equipamento;
    }

    public void setEquipamento(Equipamento equipamento) {
        this.equipamento = equipamento;
    }

}
