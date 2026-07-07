package model;

public class Tecnico implements Industria {
    private int codigo;
    private String nome;
    private int matricula;
    private String setor;
    private String Telefone;


    public Tecnico(int codigo, String nome, int matricula, String setor, String telefone) {
        this.codigo = codigo;
        this.nome = nome;
        this.matricula = matricula;
        this.setor = setor;
        Telefone = telefone;
    }

    @Override
    public void consultar(int codigo) {
        
    }

    @Override
    public void listar() {
        
    }
    
}
