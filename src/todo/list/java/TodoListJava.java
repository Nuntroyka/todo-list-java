/*
 * GAGNON Alban, Groupe D, 2A
 */
package todo.list.java;

import java.util.ArrayList;
import java.util.Scanner;

public class TodoListJava {

    public static void main(String[] args) {
        ArrayList<Tache> taches = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        boolean continuer = true;
        while (continuer) {
            System.out.println("Bienvenue dans le menu :\n Tapez 1 pour ajouter une tache\n Tapez 2 pour afficher les taches\n Tappez 0 pour quitter le menu");
            int a = Integer.parseInt(sc.nextLine());
            switch (a) {
                case 1:
                    System.out.println("quel est le nom de la tache que vous voulez ajouter ?");
                    String txt = sc.nextLine();
                    Tache t = new Tache(txt);
                    taches.add(t);
                    System.out.println(taches.size());
                    break;

                case 2:
                    if (taches.size() == 0) {
                        System.out.println("Aucune tache pour le moment");
                    } else {
                        for (int i = 0; i < taches.size(); i++) {
                            System.out.println((i + 1) + ". " + taches.get(i));
                        }
                    }
                    break;
                case 0:
                    continuer = false;
                    break;
                default:
                    System.out.println("Ce choix n'est pas dans la liste, reessayez");
            }
        }
        System.out.println(
                "Au revoir, à la prochaine fois !");

    }

}
