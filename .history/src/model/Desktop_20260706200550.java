package model;

public class Desktop extends Equipamentos implements Industria {

    private String processador;
    private String ssd;
    private String cooler;
    private int memoriaRAM;

    public Desktop(int codigo, String nome, String categoria, String fabricante, String modelo, String setor,
            String dataInstalacao, String status, String processador, String sdd, String cooler, int memoriaRAM) {
        super(codigo, nome, categoria, fabricante, modelo, setor, dataInstalacao, status);
        this.processador = processador;
        this.ssd
    }

    @Override
    public void consultar() {
        
    }

    @Override
    public void listar() {
        
    }

    @Override
    public void alterarInfo() {
        
    }

}
