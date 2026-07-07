package model;

public class Equipamento {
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
}
