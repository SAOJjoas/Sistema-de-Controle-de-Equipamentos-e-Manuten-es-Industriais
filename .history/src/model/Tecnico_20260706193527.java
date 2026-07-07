package model;

public class Tecnico extends Industria{
    private int codigo;
    private String nome;
    private String matricula;
    private String setor;
    private String telefone;

    public Tecnico(String nome, String matricula, String setor, String telefone) {
        this.nome = nome;
        this.matricula = matricula;
        this.setor = setor;
        this.telefone = telefone;
    }

    public void mudarInformacoes(String nome, String matricula, String setor, String telefone) {
        this.nome = nome;
        this.matricula = matricula;
        this.setor = setor;
        this.telefone = telefone;
    }

    public void listarTecnico() {
        System.out.println("=================\n");
        System.out.println("Código: " + codigo + "\nNome: " + nome + "\nMatricula: " + matricula + "\nSetor: " + setor
                + "\nTelefone: " + telefone);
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

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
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
