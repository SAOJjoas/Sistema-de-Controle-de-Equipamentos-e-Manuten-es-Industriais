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
            System.out.println("\nSetor: " + setor);
            System.out.println("\nTelefone: " + telefone);
            System.out.println("\n==================");
        }
    }

    public void alterarInfo(int codigo, String nome, int matricula, String setor, String telefone){
        this.codigo = codigo;
        this.nome = nome;
        this.matricula = matricula;
        this.setor = setor;
        this.telefone = telefone;
    }

    public void excluir(){
        if(list != null){
            list.remove(this);
            System.out.println("Técnico Excluido");
        }
    }

    public void listar(){
        for(Tecnico t : list){
            int i = 0;
            t.consultar(i);
            int ++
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
