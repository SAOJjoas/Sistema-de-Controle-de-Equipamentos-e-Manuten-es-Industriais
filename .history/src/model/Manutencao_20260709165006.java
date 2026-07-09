package model;

import java.time.LocalDate;
import java.util.ArrayList;

import exception.manutencaoAbertaException;

public class Manutencao {
    private int codigo;
    private Equipamento equip;
    private Tecnico tec;
    private LocalDate dataA;
    private LocalDate dataE;
    private String tipoManutecao;
    private String descricao;
    private String situacao;

    public Manutencao(int codigo, Equipamento equip, Tecnico tec, String tipoManutecao,
            String descricao, ArrayList<Equipamento> listEquipamento, ArrayList<Tecnico> listTecnico) {
        
        if(listEquipamento.get(equip.getCodigo() -1))

        this.codigo = codigo;
        this.equip = equip;
        this.tec = tec;
        this.dataA = null;
        this.dataE = null;
        this.tipoManutecao = tipoManutecao;
        this.descricao = descricao;
        this.situacao = "Aberto";
        this.equip.setStatus("Inativo");
    }

    public void consultar() {
        if (codigo == this.codigo) {
            System.out.println("\nCódigo: " + codigo);
            System.out.println("\nEquipamento: " + equip.getCodigo() + " " + equip.getNome());
            System.out.println("\nTécnico: " + tec.getCodigo() + " " + tec.getNome());
            System.out.println("\nData de Abertura: " + dataA);
            System.out.println("\nData de Encerramento: " + dataE);
            System.out.println("\nTipo de Manutenção: " + tipoManutecao);
            System.out.println("\nDescrição: " + descricao);
            System.out.println("\nSituação: " + situacao);
            System.out.println("\n==================");
        }
    }

    public void alterarSituacao(){
        situacao = "Em andamento";
        equip.setStatus("Em Manutenção");
        dataA = LocalDate.now();
    }

    public void finalizar(){
        situacao = "Finalizada";
        equip.setStatus("Operando");
        dataE = LocalDate.now();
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

    public LocalDate getDataA() {
        return dataA;
    }

    public void setDataA(LocalDate dataA) {
        this.dataA = dataA;
    }

    public LocalDate getDataE() {
        return dataE;
    }

    public void setDataE(LocalDate dataE) {
        this.dataE = dataE;
    }

}
