package model;

import exception.naoUnicoException;
import exception.nullException;

public class Tecnico {
    private int codigo;
    private String nome;
    private static int matricula;
    private String setor;
    private String telefone;

    public Tecnico(int codigo, String nome, int matricula, String setor, String telefone) throws nullException, naoUnicoException{

        if(nome.isEmpty() || setor.isEmpty()){
            throw new nullException("NOME E SETOR NÃO PODE ESTAR NULAS");
        }

        if(matricula.)

        this.codigo = codigo;
        this.nome = nome;
        this.matricula = matricula;
        this.setor = setor;
        this.telefone = telefone;
    }

    public void consultar() {
        System.out.println("\nCódigo: " + codigo);
        System.out.println("\nNome: " + nome);
        System.out.println("\nMatricula: " + matricula);
        System.out.println("\nSetor: " + setor);
        System.out.println("\nTelefone: " + telefone);
        System.out.println("\n==================");
    }

    public void alterarInfo(int codigo, String nome, int matricula, String setor, String telefone){
        this.codigo = codigo;
        this.nome = nome;
        this.matricula = matricula;
        this.setor = setor;
        this.telefone = telefone;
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
