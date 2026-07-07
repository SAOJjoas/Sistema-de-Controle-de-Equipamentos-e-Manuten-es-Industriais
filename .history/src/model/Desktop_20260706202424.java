package model;

public class Desktop extends Equipamentos {

    private String processador;
    private String ssd;
    private String cooler;
    private int memoriaRAM;

    public Desktop(int codigo, String nome, String categoria, String fabricante, String modelo, String setor,
            String dataInstalacao, String status, String processador, String ssd, String cooler, int memoriaRAM) {
        super(codigo, nome, categoria, fabricante, modelo, setor, dataInstalacao, status);
        this.processador = processador;
        this.ssd = ssd;
        this.cooler = cooler;
        this.memoriaRAM = memoriaRAM;
    }

    @Override
    public void alterarInfo(int codigo, String nome, String categoria, String fabricante, String modelo, String setor,
            String dataInstalacao, String status, String processador, String ssd, String cooler, int memoriaRAM) {
        super(codigo, nome, categoria, fabricante, modelo, setor, dataInstalacao, status);
        this.processador = processador;
        this.ssd = ssd;
        this.cooler = cooler;
        this.memoriaRAM = memoriaRAM;
    }



    @Override
    public void consultar(int codigo) {
        super.consultar(codigo);
        System.out.println("\nProcessador: " + processador);
        System.out.println("\nSSD: " + ssd);
        System.out.println("\nCooler: " + cooler);
        System.out.println("\nMemória RAM: " + memoriaRAM);
    }

    @Override
    public void listar() {
        super.listar();
        System.out.println("\nProcessador: " + processador);
        System.out.println("\nSSD: " + ssd);
        System.out.println("\nCooler: " + cooler);
        System.out.println("\nMemória RAM: " + memoriaRAM);
    }
}
