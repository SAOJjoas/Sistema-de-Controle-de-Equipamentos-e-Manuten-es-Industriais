package model;

import java.util.ArrayList;

public class Tecnico {
    private int codigo;
    private String nome;
    private int matricula;
    private String setor;
    private String telefone;
    private ArrayList<Tecnico> list = new ArrayList<>();

    public Tecnico(int codigo, String nome, int matricula, String setor, String telefone, ArrayList<Tecnico> list) {
        this.codigo = codigo;
        this.nome = nome;
        this.matricula = matricula;
        this.setor = setor;
        this.telefone = telefone;
        this.list = list;
    }

    public void consultar(int codigo) {
        if (codigo == this.codigo) {
            System.out.println("\nCódigo: " + codigo);
            System.out.println("\nNome: " + nome);
            System.out.println("\nMatricula: " + matricula);
            System.out.println("\nFabricante: " + fabricante);
            System.out.println("\nModelo: " + modelo);
            System.out.println("\nSetor: " + setor);
            System.out.println("\nData: " + data);
            System.out.println("\nStatus: " + status);
            System.out.println("\n==================");
        }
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

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

}
