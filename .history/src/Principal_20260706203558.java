import java.util.ArrayList;
import java.util.Scanner;

import model.Equipamentos;

public class Principal {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        ArrayList<Equipamentos> equips = new ArrayList<>();

        System.out.println(
                "======== Menu ========\n1 -> Equipamentos\n2 -> Técnicos\n3 -> Manutenções\n4 -> Relatórios\n0 -> SAIR\n-> ");
        switch (sc.nextInt()) {
            case 1:
                System.out.println("======== Equipamentos ========\n1 -> Cadastrar\n2 -> Alterar Informações\n3 -> Consultar por Código\n4 -> Excluir\n5 -> Listar");
                switch(sc.nextInt()){
                    case 1:
                        System.out.println("======== Cadastrar ========\n1 -> Desktop");
                        switch(sc.nextInt()){
                            case 1:
                                System.out.println("Digite o nome: \n");
                                String nome = sc.next();
                                
                        }
                }
                break;
        }
    }
}
