package model;

public class Desktop extends Equipamentos implements Industria{

    public Desktop(int codigo, String nome, String categoria, String fabricante, String modelo, String setor,
            String dataInstalacao, String status) {
        super(codigo, nome, categoria, fabricante, modelo, setor, dataInstalacao, status);
        //TODO Auto-generated constructor stub
    }

    private String processador;
    private String sdd;
    private String cooler;
    private int memoriaRAM;

    @Override
    public void cadastrar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'cadastrar'");
    }

    @Override
    public void consultar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'consultar'");
    }

    @Override
    public void alterarInfo() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'alterarInfo'");
    }

    @Override
    public void listar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listar'");
    }
    
}
