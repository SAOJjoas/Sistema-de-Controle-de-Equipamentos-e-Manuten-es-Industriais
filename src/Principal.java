import java.time.LocalDate;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

import exception.equipamentoInexistenteException;
import exception.excluirException;
import exception.finalizadoException;
import exception.manutencaoAbertaException;
import exception.naoUnicoException;
import exception.nullException;
import exception.statusException;
import exception.tecnicoInexistenteException;
import model.Equipamento;
import model.Manutencao;
import model.Tecnico;

public class Principal {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        ArrayList<Equipamento> equips = new ArrayList<>();
        ArrayList<Tecnico> tecs = new ArrayList<>();
        ArrayList<Manutencao> manus = new ArrayList<>();
        int codE = 1, codT = 1, codM = 1, quantA = 0, quantF = 0;
        boolean rodando = true;
        while (rodando) {
            System.out.print("==== Menu ====\n");
            System.out.print(
                    "1 -> Equipamentos\n2 -> Técnicos\n3 -> Manutenções\n4 -> Relatórios\n0 -> Encerrar Sistema\n-> ");
            try{
            switch (sc.nextInt()) {
                case 1:
                    System.out.print("==== Equipamentos ====\n");
                    System.out.print(
                            "1 -> Registrar\n2 -> Consultar\n3 -> Alterar Informações\n4 -> Excluir\n5 -> Listar\n0 -> Voltar\n-> ");

                    switch (sc.nextInt()) {
                        case 1:
                            try{
                                System.out.println("==== Registrar ====\n");
                                System.out.print("ID: " + codE + "\nDigite o nome do Equipamento:\n-> ");
                                String nome = sc.next();
                                System.out.print("ID: " + codE + "\nDigite a categoria do Equipamento:\n-> ");
                                String categoria = sc.next();
                                System.out.print("ID: " + codE + "\nDigite o fabricante do Equipamento:\n-> ");
                                String fabricante = sc.next();
                                System.out.print("ID: " + codE + "\nDigite o modelo do equipamento:\n-> ");
                                String modelo = sc.next();
                                System.out.print("ID: " + codE + "\nDigite o setor onde o equipamento foi instalado:\n-> ");
                                String setor = sc.next();
                                System.out.print("ID: " + codE + "\nDigite a data de instalação do equipamento:\n-> ");
                                String data = sc.next();
                                System.out.print("ID: " + codE + "\nDigite o status do Equipamento [Operando || Inativo]:\n-> ");
                                String status = sc.next();
    
                                equips.add(new Equipamento(codE, nome, categoria, fabricante, modelo, setor, data, status));
                                codE++;
                            } catch(statusException e){
                                System.err.println("ERRO: " + e.getMessage());
                            } catch(nullException e){
                                System.err.println("ERRO: " + e.getMessage());
                            }
                            break;
                        case 2:
                            System.out.printf("==== Consultar ====\n");
                            System.out.print("Digite o código:\n-> ");
                            try {
                                int codi = sc.nextInt();
                                verificarCodigo(codE,codi);

                                equips.get(codi - 1).consultar();
                            } catch(InputMismatchException e){
                                System.out.println("ERRO: " + e.getMessage());
                            }
                            break;
                        case 3:
                            try{
                                System.out.println("==== Alterar Informações ====\n");
                                System.out.print("Digite o código do Equipamento para altera-lo:\n-> ");
                                int codNew = sc.nextInt();
                                System.out.print("Digite o nome do Equipamento:\n-> ");
                                String nomeNew = sc.next();
                                System.out.print("Digite a categoria do Equipamento:\n-> ");
                                String categoriaNew = sc.next();
                                System.out.print("Digite o fabricante do Equipamento:\n-> ");
                                String fabricanteNew = sc.next();
                                System.out.print("Digite o modelo do equipamento:\n-> ");
                                String modeloNew = sc.next();
                                System.out.print("Digite o setor onde o equipamento foi instalado:\n-> ");
                                String setorNew = sc.next();
                                System.out.print("Digite a data de instalação do equipamento:\n-> ");
                                String dataNew = sc.next();
                                System.out.print("Digite o status do Equipamento:\n-> ");
                                String statusNew = sc.next();

                                verificarCodigo(codE, codNew);

                                equips.get(1).alterarInfo(codNew, nomeNew, categoriaNew, fabricanteNew, modeloNew, setorNew,
                                        dataNew, statusNew);
                            } catch(InputMismatchException e){
                                System.out.println("ERRO: " + e.getMessage());
                            }
                            break;
                        case 4:
                            System.out.print("==== Excluir ====\n");
                            System.out.print("Digite o código do Equipamento para exclui-lo:\n-> ");
                            try{
                                int codExclude = sc.nextInt();
                                verificarCodigo(codE, codExclude);
                                verificarStatus(codExclude, manus);

                                equips.remove(equips.get(codExclude));
                            } catch(InputMismatchException e){
                                System.out.println("ERRO: " + e.getMessage());
                            } catch(excluirException e){
                                System.err.println("ERRO: " + e.getMessage());
                            }
                            break;
                        case 5:
                            System.out.print("==== Listar ====\n");
                            for (Equipamento e : equips) {
                                e.consultar();
                            }
                            break;
                        case 0:
                            break;
                        default:
                            System.out.println("DIGITO INCORRETO");
                            break;
                    }
                    break;
                case 2:
                    System.out.print("==== Técnicos ====\n");
                    System.out.print(
                            "1 -> Registrar\n2 -> Consultar\n3 -> Alterar Informações\n4 -> Excluir\n5 -> Listar\n0 -> Voltar\n-> ");

                    switch (sc.nextInt()) {
                        case 1:
                            try{
                                System.out.println("==== Registrar ====\n");
                                System.out.print("Digite o nome do Técnico:\n-> ");
                                String nome = sc.next();
                                System.out.print("Digite a matricula do Técnico:\n-> ");
                                int matricula = sc.nextInt();
                                System.out.print("Digite o setor do Técnico:\n-> ");
                                String setor = sc.next();
                                System.out.print("Digite o telefone do Técnico:\n-> ");
                                String telefone = sc.next();

                                verificarMatricula(tecs, matricula);
    
                                tecs.add(new Tecnico(codT, nome, matricula, setor, telefone));
                                codT++;
                            } catch(naoUnicoException e){
                                System.out.println("ERRO: " + e.getMessage());
                            } catch(InputMismatchException e){
                                System.err.println("ERRO: " + e.getMessage());
                            }
                            break;
                        case 2:
                            System.out.printf("==== Consultar ====\n");
                            System.out.print("Digite o código:\n-> ");
                            try{
                                int codi = sc.nextInt();
                                verificarCodigo(codT, codi);
    
                                tecs.get(codi - 1).consultar();
                            } catch(InputMismatchException e){
                                System.out.println("ERRO: " + e.getMessage());
                            }
                            break;
                        case 3:
                            try{
                                System.out.println("==== Alterar Informações ====\n");
                                System.out.print("Digite o código do Técnico para altera-lo:\n-> ");
                                int codNew = sc.nextInt();
                                System.out.print("Digite o nome do Técnico:\n-> ");
                                String nomeNew = sc.next();
                                System.out.print("Digite a matricula do Técnico:\n-> ");
                                int matriculaNew = sc.nextInt();
                                System.out.print("Digite o setor do Técnico:\n-> ");
                                String setorNew = sc.next();
                                System.out.print("Digite o telefone do Técnico:\n-> ");
                                String telefoneNew = sc.next();

                                verificarCodigo(codT, matriculaNew);
                                verificarMatricula(tecs, matriculaNew);
    
                                tecs.get(codNew).alterarInfo(codNew, nomeNew, matriculaNew, setorNew, telefoneNew);
                            } catch(InputMismatchException e){
                                System.out.println("ERRO: " + e.getMessage());
                            } catch(naoUnicoException e){
                                System.out.println("ERRO: " + e.getMessage());
                            }
                            break;
                        case 4:
                            System.out.print("==== Excluir ====\n");
                            System.out.print("Digite o código do Equipamento para exclui-lo:\n-> ");
                            try{
                                int codExclude = sc.nextInt();
                                verificarCodigo(codT, codExclude);
                                verificarStatus(codExclude, manus);

                                tecs.remove(tecs.get(codExclude));
                            } catch(InputMismatchException e){
                                System.out.println("ERRO: " + e.getMessage());
                            } catch(excluirException e){
                                System.err.println("ERRO: " + e.getMessage());
                            }
                            break;
                        case 5:
                            System.out.print("==== Listar ====\n");
                            for (Tecnico t : tecs) {
                                t.consultar();
                            }
                            break;
                        case 0:
                            break;
                        default:
                            System.out.println("DIGITO INCORRETO");
                            break;
                    }
                    break;
                case 3:
                    System.out.print("==== Manutenção ====\n");
                    System.out.print(
                            "1 -> Registrar\n2 -> Consultar\n3 -> Alterar Situação da Manutenção\n4 -> Finalizar\n5 -> Listar\n0 -> Voltar\n-> ");

                    switch (sc.nextInt()) {
                        case 1:
                            try{
                                System.out.println("==== Registrar ====\n");
                                System.out.print("Digite o código do Equipamento:\n-> ");
                                int codEquipa = sc.nextInt();
                                System.out.print("Digite o código do Técnico:\n-> ");
                                int codTec = sc.nextInt();
                                System.out.print("Digite o tipo de Manutenção [Preventiva || Corretiva]:\n-> ");
                                String tipo = sc.next();
                                System.out.print("Digite a descrição da Manutenção:\n-> ");
                                String descricao = sc.next();

                                verificarCodigo(codE, codEquipa);
                                verificarCodigo(codT, codTec);
                                verificarManutencao(manus, codEquipa);
                                verificarEquipamento(codEquipa, codE);
                                verificarTecnico(codTec, codT);
    
                                manus.add(new Manutencao(codM, equips.get(codEquipa - 1), tecs.get(codTec - 1), tipo, descricao));
                                codM++;
                                quantA ++;
                            } catch(InputMismatchException e){
                                System.out.println("ERRO: " + e.getMessage());
                            } catch(equipamentoInexistenteException e){
                                System.err.println("ERRO: " + e.getMessage());
                            } catch(tecnicoInexistenteException e){
                                System.err.println("ERRO: " + e.getMessage());
                            } catch(manutencaoAbertaException e){
                                System.err.println("ERRO: " + e.getMessage());
                            }
                            break;
                        case 2:
                            System.out.printf("==== Consultar ====\n");
                            System.out.print("Digite o código:\n-> ");
                            try{
                                int codi = sc.nextInt();
                                verificarCodigo(codM, codi);

                                manus.get(codi - 1).consultar();
                            } catch(InputMismatchException e){
                                System.out.println("ERRO: " + e.getMessage());
                            }
                            break;
                        case 3:
                            try{
                                System.out.print("==== Abrir Manutenção ====\n");
                                System.out.print("Digite o codigo do chamado para abrir a Manutenção:\n-> ");
                                int codigo = sc.nextInt();

                                verificarCodigo(codM, codigo);
                                
                                manus.get(codigo - 1).alterarSituacao();
                            } catch(InputMismatchException e){
                                System.out.println("ERRO: " + e.getMessage());
                            }
                            break;
                        case 4:
                            System.out.print("==== Finalizar ====\n");
                            System.out.print("Digite o codigo do chamado para alterar a situação da Manutenção:\n-> ");
                            try{
                                int codigo1 = sc.nextInt();

                                verificarCodigo(codM, codigo1);
                                verificarFinalizado(codigo1, manus);
    
                                manus.get(codigo1 - 1).finalizar();
                                quantF++;
                                quantA --;
                            } catch(InputMismatchException e){
                                System.out.println("ERRO: " + e.getMessage());
                            } catch(finalizadoException e){
                                System.err.println("ERRO: " + e.getMessage());
                            }
                            break;
                        case 5:
                            System.out.print("==== Listar ====\n");
                            for(Manutencao m : manus){
                                m.consultar();
                            }
                            break;
                        case 0:
                            break;
                        default:
                            System.out.println("DIGITO INCORRETO");
                            break;
                    }
                    break;
                case 4:
                    int quantPE[] = new int[equips.size()];
                    int contEmManutencao = 0, contAtivo = 0, contInativo = 0;
                    for(Equipamento e : equips){
                        if(e.getStatus().equals("Em Manutenção")){
                            contEmManutencao ++;
                        }
                        if(e.getStatus().equals("Operando")){
                            contAtivo ++;
                        }
                        if(e.getStatus().equals("Inativo")){
                            contInativo ++;
                        }
                    }

                    for(Manutencao m : manus){
                        for(int i = 0; i < equips.size(); i++){
                            if(i == m.getCodigo() - 1){
                                quantPE[i] += 1;
                            }
                        }
                    }
                    
                    System.out.print("==== Relatórios ====\n");
                    System.out.println("Total de Equipamentos cadastrados: " + equips.size());
                    System.out.println("Total de Técnicos cadastrados: " + tecs.size());
                    System.out.println("Total de Equipamentos em Manutenção: " + contEmManutencao);
                    System.out.println("Total de Equipamentos Ativos: " + contAtivo);
                    System.out.println("Total de Equipamentos Inativos: " + contInativo);
                    System.out.println("Total de Manutenções Abertas: " + quantA);
                    System.out.println("Total de Manutenções Finalizadas: " + quantF);
                    System.out.println("==== Total de Manutenções por Equipamento ====");
                    for (int i = 0; i < equips.size(); i++){
                        Equipamento e = equips.get(i);
                        int cont = 0;
                        for(Manutencao m : manus){
                            if (m.getEquip().getCodigo() == e.getCodigo()) {
                                cont ++;
                            }
                        }
                        System.out.println("Equipamento: " + e.getCodigo() + " " + e.getNome() + " Total Munutenções: " + cont);
                    }
                    
                    break;
                case 0:
                    System.out.print("Saindo...");
                    rodando = false;
                    break;
                default:
                    System.out.println("DIGITO INCORRETO");
                    break;
            }
        } catch(InputMismatchException e){
            System.err.println("ERRO: DIGITE APENAS NUMEROS INTEIROS");
            sc.next();
        }
    }
}

    public static void verificarCodigo(int tamanhoLista, int codigoDigitado) throws InputMismatchException{
        if(codigoDigitado > tamanhoLista || codigoDigitado < 0){
            throw new InputMismatchException("CÓDIGO NÃO EXISTE");
        }
    }

    public static void verificarMatricula(ArrayList<Tecnico> listTecnico, int matricula) throws naoUnicoException{
        for(Tecnico t : listTecnico){
            if(matricula == t.getMatricula()){
                throw new naoUnicoException("MATRICULA JÁ EXISTENTE");
            }
        }
    }

    public static void verificarEquipamento(int codigoEquipamento, int tamanhoEquipamento) throws equipamentoInexistenteException{
        if(codigoEquipamento > tamanhoEquipamento || codigoEquipamento <= 0){
            throw new equipamentoInexistenteException("EQUIPAMENTO INEXISTENTE");
        }
    }

    public static void verificarTecnico(int codigoTecnico, int tamanhoTecnico) throws tecnicoInexistenteException{
        if(codigoTecnico > tamanhoTecnico || codigoTecnico <= 0){
            throw new tecnicoInexistenteException("TECNICO INEXISTENTE");
        }
    }

    public static void verificarManutencao(ArrayList<Manutencao> listManutencao, int codigoEquipamento) throws manutencaoAbertaException{
        for(Manutencao m : listManutencao){
            if(codigoEquipamento == m.getEquip().getCodigo() && (m.getSituacao().equals("Aberta")) || codigoEquipamento == m.getEquip().getCodigo() && (m.getSituacao().equals("Em Andamento"))){
                throw new manutencaoAbertaException("O EQUIPAMENTO SÓ PODE RECEBER UMA NOVA MANUTENÇÃO SE A MANUTENÇÃO ANTERIOR FOR FINALIZADA");
            }
        }
    }

    public static void verificarStatus(int codigo,ArrayList<Manutencao> listManutencao) throws excluirException{
        for(Manutencao m: listManutencao){
            if(m.getSituacao().equals("Aberta") && m.getEquip().getCodigo() == codigo || m.getSituacao().equals("Aberta") && m.getTec().getCodigo() == codigo){
                throw new excluirException("NÃO PODE EXCLUIR O EQUIPAMENTO/TÉCNICO QUE ESTEJA COM A MANUTENÇÃO EM ABERTO");
            }
        }
    }

    public static void verificarFinalizado(int codigo, ArrayList<Manutencao> listManutencao) throws finalizadoException{
        for(Manutencao m : listManutencao){
            if(m.getCodigo() == codigo && m.getSituacao().equals("Finalizado")){
                throw new finalizadoException("NÃO É POSSIVEL FINALIZAR UMA MANUTENÇÃO DUAS VEZES");
            }
        }
    }
}