package model;

import java.util.ArrayList;

public class Equipamento {
    private int codigo;
    private String nome;
    private String categoria;
    private String fabricante;
    private String modelo;
    private String setor;
    private String data;
    private String status;
    private ArrayList<Equipamento> list = new ArrayList<>();

    public Equipamento(int codigo, String nome, String categoria, String fabricante, String modelo, String setor,
            String data, String status, ArrayList<Equipamento> list) {
        this.codigo = codigo;
        this.nome = nome;
        this.categoria = categoria;
        this.fabricante = fabricante;
        this.modelo = modelo;
        this.setor = setor;
        this.data = data;
        this.status = status;
        this.list = list;
    }

    public void consultar(int codigo) {
        if (codigo == this.codigo) {
            System.out.println("\n==== Consulta ====");
            System.out.println("\nCódigo: " + codigo);
            System.out.println("\nNome: " + nome);
            System.out.println("\nCategoria: " + categoria);
            System.out.println("\nFabricante: " + fabricante);
            System.out.println("\nModelo: " + modelo);
            System.out.println("\nSetor: " + setor);
            System.out.println("\nData: " + data);
            System.out.println("\nStatus: " + status);
        }
    }

    public void alterarInfo(int codigo, String nome, String categoria, String fabricante, String modelo, String setor,
            String data, String status) {
        this.codigo = codigo;
        this.nome = nome;
        this.categoria = categoria;
        this.fabricante = fabricante;
        this.modelo = modelo;
        this.setor = setor;
        this.data = data;
        this.status = status;
    }

    public void excluir(){
        if(list != null){
            list.remove(this);
            System.out.println("Equipamento Excluido");
        }
    }

    public void listar(){
        System.out.println("\n===============");
            System.out.println("\nCódigo: " + codigo);
            System.out.println("\nNome: " + nome);
            System.out.println("\nCategoria: " + categoria);
            System.out.println("\nFabricante: " + fabricante);
            System.out.println("\nModelo: " + modelo);
            System.out.println("\nSetor: " + setor);
            System.out.println("\nData: " + data);
            System.out.println("\nStatus: " + status);
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
