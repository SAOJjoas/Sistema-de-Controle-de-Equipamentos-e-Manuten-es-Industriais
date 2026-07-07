import java.util.ArrayList;
import java.util.Scanner;

import model.Desktop;
import model.Equipamentos;

public class Principal {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        ArrayList<Equipamentos> equips = new ArrayList<>();

        System.out.println("======== Menu ========\n1 -> Equipamentos\n2 -> Técnicos\n3 -> Manutenções\n4 -> Relatórios\n0 -> SAIR\n-> ");
        switch(sc.nextInt()){
            case 1 :
                equips.add(new Desktop(0, null, null, null, null, null, null, null, null, null, null, 0));
        }
    }
}
