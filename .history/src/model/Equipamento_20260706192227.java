package model;

import C:\Users\joas_schmidt\Documents\SA\src\util.java;

public class Equipamento extends util {
    private int codigo;
    private String nome;
    private String categoria;
    private String fabricante;
    private String modelo;
    private String setor;
    private String data;
    private String status;

    public Equipamento(String nome, String categoria, String fabricante, String modelo, String setor, String data,
            String status) {
        this.nome = nome;
        this.categoria = categoria;
        this.fabricante = fabricante;
        this.modelo = modelo;
        this.setor = setor;
        this.data = data;
        this.status = status;
    }

    public void mudarInformacoes(String nome, String categoria, String fabricante, String modelo, String setor,
            String data, String status) {
        this.nome = nome;
        this.categoria = categoria;
        this.fabricante = fabricante;
        this.modelo = modelo;
        this.setor = setor;
        this.data = data;
        this.status = status;
    }

    public void listarEquipamentos() {
        System.out.println("=================\n");
        System.out.println("Código: " + codigo + "\nNome: " + nome + "\nCategoria: " + categoria + "\nFabricante: "
                + fabricante + "\nModelo: " + modelo + "\nSetor: " + setor + "\nData: " + data + "\nStatus: " + status);
        System.out.println("=================\n");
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
