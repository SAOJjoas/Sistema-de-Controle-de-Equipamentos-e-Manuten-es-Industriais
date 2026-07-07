package model;

import java.util.ArrayList;

public class Manutencao {
    private int codigo;
    private Equipamento equip;
    private Tecnico tec;
    private String dataA;
    private String dataE;
    private String tipoManutecao;
    private String descricao;
    private String situacao;
    private ArrayList<Manutencao> list = new ArrayList<>();

    public Manutencao(int codigo, Equipamento equip, Tecnico tec, String dataA, String dataE, String tipoManutecao,
            String descricao, String situacao, ArrayList<Manutencao> list) {
        this.codigo = codigo;
        this.equip = equip;
        this.tec = tec;
        this.dataA = dataA;
        this.dataE = dataE;
        this.tipoManutecao = tipoManutecao;
        this.descricao = descricao;
        this.situacao = situacao;
        this.list = list;
    }

    public void consultar(int codigo) {
        if (codigo == this.codigo) {
            System.out.println("\nCódigo: " + codigo);
            System.out.println("\nEquipamento: " + equip.getCodigo());
            System.out.println("\nTécnico: " + tec.getCodigo());
            System.out.println("\nData de Abertura: " + dataA);
            System.out.println("\nData de Encerramento: " + dataE);
            System.out.println("\nTipo de Manutenção: " + tipoManutecao);
            System.out.println("\nDescrição: " + descricao);
            System.out.println("\nSituação: " + situacao);
            System.out.println("\n==================");
        }
    }

    public void alterarSituacao(String situacao){
        this.situacao = situacao;
    }

    public void finalizar(){
            //ADICIONAR DEPOIS!!!
    }

    public void listar(){
        for(Manutencao m : list){
            int i = 0;
            System.out.println("\nCódigo: " + codigo);
            System.out.println("\nEquipamento: " + equip.getCodigo());
            System.out.println("\nTécnico: " + tec.getCodigo());
            System.out.println("\nData de Abertura: " + dataA);
            System.out.println("\nData de Encerramento: " + dataE);
            System.out.println("\nTipo de Manutenção: " + tipoManutecao);
            System.out.println("\nDescrição: " + descricao);
            System.out.println("\nSituação: " + situacao);
            System.out.println("\n==================");
        }
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public Equipamento getEquip() {
        return equip;
    }

    public void setEquip(Equipamento equip) {
        this.equip = equip;
    }

    public Tecnico getTec() {
        return tec;
    }

    public void setTec(Tecnico tec) {
        this.tec = tec;
    }

    public String getDataA() {
        return dataA;
    }

    public void setDataA(String dataA) {
        this.dataA = dataA;
    }

    public String getDataE() {
        return dataE;
    }

    public void setDataE(String dataE) {
        this.dataE = dataE;
    }

    public String getTipoManutecao() {
        return tipoManutecao;
    }

    public void setTipoManutecao(String tipoManutecao) {
        this.tipoManutecao = tipoManutecao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getSituacao() {
        return situacao;
    }

    public void setSituacao(String situacao) {
        this.situacao = situacao;
    }

}
