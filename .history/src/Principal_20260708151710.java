import java.util.ArrayList;
import java.util.Scanner;

import model.Equipamento;
import model.Manutencao;
import model.Tecnico;

public class Principal {
    public static void main(String[] args) throws Exception {
        while (true) {
            Scanner sc = new Scanner(System.in);
            ArrayList<Equipamento> equips = new ArrayList<>();
            ArrayList<Tecnico> tecs = new ArrayList<>();
            ArrayList<Manutencao> manus = new ArrayList<>();
            int codE = 1, codT = 1, codM = 1;
            System.out.print("==== Menu ====\n");
            System.out.print(
                    "1 -> Equipamentos\n2 -> Técnicos\n3 -> Manutenções\n4 -> Relatórios\n0 -> Encerrar Sistema\n-> ");

            switch (sc.nextInt()) {
                case 1:
                    System.out.print("==== Equipamentos ====\n");
                    System.out.print(
                            "1 -> Registrar\n2 -> Consultar\n3 -> Alterar Informações\n4 -> Excluir\n5 -> Listar\n0 -> Voltar\\n-> ");

                    switch (sc.nextInt()) {
                        case 1:
                            System.out.println("==== Registrar ====\n");
                            System.out.print("Digite o nome do Equipamento:\n-> ");
                            String nome = sc.next();
                            System.out.print("Digite a categoria do Equipamento:\n-> ");
                            String categoria = sc.next();
                            System.out.print("Digite o fabricante do Equipamento:\n-> ");
                            String fabricante = sc.next();
                            System.out.print("Digite o modelo do equipamento:\n-> ");
                            String modelo = sc.next();
                            System.out.print("Digite o setor onde o equipamento foi instalado:\n-> ");
                            String setor = sc.next();
                            System.out.print("Digite a data de instalação do equipamento:\n-> ");
                            String data = sc.next();
                            System.out.print("Digite o status do Equipamento:\n-> ");
                            String status = sc.next();

                            equips.add(new Equipamento(codE, nome, categoria, fabricante, modelo, setor, data, status));
                            codE++;
                            break;
                        case 2:
                            System.out.printf("==== Consultar ====\n");
                            System.out.print("Digite o código:\n-> ");
                            int codi = sc.nextInt();
                            equips.get(codi-1).consultar(codi);
                            break;
                        case 3:
                            System.out.print("==== Alterar Informações ====\n");
                            System.out.print("Digite o código do equipamento para alterar:\n-> ");
                            int codiE = sc.nextInt();
                            System.out.print("Digite o nome do Equipamento:\n-> ");
                            String nomeN = sc.next();
                            System.out.print("Digite a categoria do Equipamento:\n-> ");
                            String categoriaN = sc.next();
                            System.out.print("Digite o fabricante do Equipamento:\n-> ");
                            String fabricanteN = sc.next();
                            System.out.print("Digite o modelo do equipamento:\n-> ");
                            String modeloN = sc.next();
                            System.out.print("Digite o setor onde o equipamento foi instalado:\n-> ");
                            String setorN = sc.next();
                            System.out.print("Digite a data de instalação do equipamento:\n-> ");
                            String dataN = sc.next();
                            System.out.print("Digite o status do Equipamento:\n-> ");
                            String statusN = sc.next();
                            equips.get(codiE - 1).alterarInfo(codiE, nomeN, categoriaN, fabricanteN, modeloN, setorN,
                                    dataN, statusN);
                            break;
                        case 4:
                            System.out.print("==== Excluir ====\n");
                            System.out.print("Digite o código do equipamento para alterar:\n-> ");
                            int codig = sc.nextInt();
                            equips.remove(equips.get(codig));
                            break;
                        case 5:
                            System.out.print("==== Listar ====\n");
                            for(Equipamento e : equips){
                                int codigo = 1;
                                e.consultar(codigo);
                                codigo ++;
                            }
                            break;
                        case 0:
                            break;
                    }
                    break;
                case 2:
                    System.out.print("==== Técnicos ====\n");
                    System.out.print(
                            "1 -> Registrar\n2 -> Consultar\n3 -> Alterar Informações\n4 -> Excluir\n5 -> Listar\n0 -> Voltar\\n-> ");

                    switch (sc.nextInt()) {
                        case 1:
                            System.out.println("==== Registrar ====\n");
                            System.out.print("Digite o nome do Técnico:\n-> ");
                            String nome = sc.next();
                            System.out.print("Digite a matricula do Técnico: \n-> ");
                            int matricula = sc.nextInt();
                            System.out.print("Digite o setor do Técnico:\n-> ");
                            String setor = sc.next();
                            System.out.print("Digite o telefone do Técnico:\n-> ");
                            String telefone = sc.next();
                            tecs.add(new Tecnico(codT, nome, matricula, setor, telefone));
                            codT++;
                            break;
                        case 2:
                            System.out.printf("==== Consultar ====\n");
                            System.out.print("Digite o código:\n-> ");
                            int codi = sc.nextInt();
                            tecs.get(codi - 1).consultar(codi);
                            break;
                        case 3:
                            System.out.print("==== Alterar Informações ====\n");
                            System.out.print("Digite o código do Técnico para alterar:\n-> ");
                            int codiT = sc.nextInt();
                            System.out.print("Digite o nome do Técnico:\n-> ");
                            String nomeN = sc.next();
                            System.out.print("Digite a matricula do Técnico: \n-> ");
                            int matriculaN = sc.nextInt();
                            System.out.print("Digite o setor do Técnico:\n-> ");
                            String setorN = sc.next();
                            System.out.print("Digite o telefone do Técnico:\n-> ");
                            String telefoneN = sc.next();

                            tecs.get(codiT - 1).alterarInfo(codiT, nomeN, matriculaN, setorN, telefoneN);
                            break;
                        case 4:
                            System.out.print("==== Excluir ====\n");
                            System.out.print("Digite o código do Técnico para alterar:\n-> ");
                            int codig = sc.nextInt();
                            tecs.remove(tecs.remove(codig));
                            break;
                        case 5:
                            System.out.print("==== Listar ====\n");
                            for(Equipamento e : equips){
                                int codigo = 1;
                                e.consultar(codigo);
                                codigo ++;
                            }
                            break;
                        case 0:
                            break;
                    }
                    break;
                case 3:

            }
        }
    }
}
