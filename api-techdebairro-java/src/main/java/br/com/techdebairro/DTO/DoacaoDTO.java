package br.com.techdebairro.DTO;

public class DoacaoDTO {
    private String nomeDoador;
    private String tipoDoador;
    private String contatoDoador;
    private EquipamentoDTO equipamento;

    public DoacaoDTO(String nomeDoador, String tipoDoador, String contatoDoador, EquipamentoDTO equipamento) {
        this.nomeDoador = nomeDoador;
        this.tipoDoador = tipoDoador;
        this.contatoDoador = contatoDoador;
        this.equipamento = equipamento;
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

    public EquipamentoDTO getEquipamento() {
        return equipamento;
    }

    public void setEquipamento(EquipamentoDTO equipamento) {
        this.equipamento = equipamento;
    }
}
