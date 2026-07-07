package model;

public class Manutencao extends Equipamento and Tecnico {
    private int codigo;
    private int equipamentoR;
    private int tecnicoR;
    private String dataAbertura;
    private String dataEncerramento;
    private String tipoManutencao;
    private String descricaoProblema;
    private String situacao;

    public Manutencao(int equipamentoR, int tecnicoR, String dataAbertura, String dataEncerramento,
            String tipoManutencao, String descricaoProblema, String situacao) {
        this.equipamentoR = equipamentoR;
        this.tecnicoR = tecnicoR;
        this.dataAbertura = dataAbertura;
        this.dataEncerramento = dataEncerramento;
        this.tipoManutencao = tipoManutencao;
        this.descricaoProblema = descricaoProblema;
        this.situacao = "Aberta";
    }

    public void alterarSituacao(String situacao){
        this.situacao = situacao;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public int getEquipamentoR() {
        return equipamentoR;
    }

    public void setEquipamentoR(int equipamentoR) {
        this.equipamentoR = equipamentoR;
    }

    public int getTecnicoR() {
        return tecnicoR;
    }

    public void setTecnicoR(int tecnicoR) {
        this.tecnicoR = tecnicoR;
    }

    public String getDataAbertura() {
        return dataAbertura;
    }

    public void setDataAbertura(String dataAbertura) {
        this.dataAbertura = dataAbertura;
    }

    public String getDataEncerramento() {
        return dataEncerramento;
    }

    public void setDataEncerramento(String dataEncerramento) {
        this.dataEncerramento = dataEncerramento;
    }

    public String getTipoManutencao() {
        return tipoManutencao;
    }

    public void setTipoManutencao(String tipoManutencao) {
        this.tipoManutencao = tipoManutencao;
    }

    public String getDescricaoProblema() {
        return descricaoProblema;
    }

    public void setDescricaoProblema(String descricaoProblema) {
        this.descricaoProblema = descricaoProblema;
    }

    public String getSituacao() {
        return situacao;
    }

    public void setSituacao(String situacao) {
        this.situacao = situacao;
    }

}
