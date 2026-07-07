package model;

public class Equipamentos implements Industria{
    private int codigo;
    private String nome;
    private String categoria;
    private String fabricante;
    private String modelo;
    private String setor;
    private String dataInstalacao;
    private String status;

    public Equipamentos(int codigo, String nome, String categoria, String fabricante, String modelo, String setor,
            String dataInstalacao, String status) {
        this.codigo = codigo;
        this.nome = nome;
        this.categoria = categoria;
        this.fabricante = fabricante;
        this.modelo = modelo;
        this.setor = setor;
        this.dataInstalacao = dataInstalacao;
        this.status = status;
    }

    public void consultar(int codigo) {
        if (codigo == this.codigo) {
            System.out.println("======== Consulta ========");
            System.out.println("\nCódigo: " + codigo);
            System.out.println("\nNome: " + nome);
            System.out.println("\nCategoria: " + categoria);
            System.out.println("\nFabricante: " + fabricante);
            System.out.println("\nModelo: " + modelo);
            System.out.println("\nSetor: " + setor);
            System.out.println("\nData Instalação: " + dataInstalacao);
            System.out.println("\nStatus: " + status);
        }
    }

    public void listar() {
        System.out.println("======== Listar ========");
        System.out.println("\nCódigo: " + codigo);
        System.out.println("\nNome: " + nome);
        System.out.println("\nCategoria: " + categoria);
        System.out.println("\nFabricante: " + fabricante);
        System.out.println("\nModelo: " + modelo);
        System.out.println("\nSetor: " + setor);
        System.out.println("\nData Instalação: " + dataInstalacao);
        System.out.println("\nStatus: " + status);
    }

    public void alterarInfo(int codigo, String nome, String categoria, String fabricante, String modelo, String setor,
            String dataInstalacao, String status) {
        
    }

    @Override
    public void alterarInfo(int codigo, String nome, String categoria, String fabricante, String modelo, String setor,
            String dataInstalacao, String status) {
        this.codigo = codigo;
        this.nome = nome;
        this.categoria = categoria;
        this.fabricante = fabricante;
        this.modelo = modelo;
        this.setor = setor;
        this.dataInstalacao = dataInstalacao;
        this.status = status;
    }

}
