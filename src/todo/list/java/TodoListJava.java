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
            System.out.println("Bienvenue dans le menu :\n Tapez 1 pour ajouter une tache\n Tapez 2 pour afficher les taches");
            System.out.println(" Tapez 3 pour valider une tache\n Tapez 4 pour invalider une tache\n Tapez 5 pour supprimer une tache\n Tappez 0 pour quitter le menu");
            int a = Integer.parseInt(sc.nextLine());
            switch (a) {
                case 1:
                    System.out.println("quel est le nom de la tache que vous voulez ajouter ?");
                    String txt = sc.nextLine();
                    Tache t = new Tache(txt);
                    taches.add(t);
                    System.out.println("Tache ajoutée");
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
                case 3:
                    if (taches.isEmpty()) {
                        System.out.println("Aucune tache a valider");
                    } else {
                        for (int i = 0; i < taches.size(); i++) {
                            System.out.println((i + 1) + ". " + taches.get(i));
                        }

                        System.out.println("Quelle tache souhaitez-vous valider ? Tapez son numéro");
                        int pos = Integer.parseInt(sc.nextLine()) - 1;
                        while (pos < 0 || pos >= taches.size()) {
                            System.out.println("Ce numéro de tache n'existe pas, veuillez réessayer");
                            pos = Integer.parseInt(sc.nextLine()) - 1;
                        }
                        taches.get(pos).check();
                    }
                    break;
                case 4:
                    if (taches.isEmpty()) {
                        System.out.println("Aucune tache a invalider");
                    } else {
                        for (int i = 0; i < taches.size(); i++) {
                            System.out.println((i + 1) + ". " + taches.get(i));
                        }

                        System.out.println("Quelle tache souhaitez-vous invalider ? Tapez son numero");
                        int posi = Integer.parseInt(sc.nextLine()) - 1;
                        while (posi < 0 || posi >= taches.size()) {
                            System.out.println("Ce numéro de tache n'existe pas, veuillez réessayer");
                            posi = Integer.parseInt(sc.nextLine()) - 1;
                        }
                        taches.get(posi).uncheck();
                    }
                    break;
                case 5:
                    if (taches.isEmpty()) {
                        System.out.println("Aucune tache a supprimer");
                    } else {
                        for (int i = 0; i < taches.size(); i++) {
                            System.out.println((i + 1) + ". " + taches.get(i));
                        }
                        System.out.println("Quelle tache souhiatez vous supprimer ?");
                        int posit = Integer.parseInt(sc.nextLine()) - 1;
                        while (posit < 0 || posit >= taches.size()) {
                            System.out.println("Ce numéro de tache n'existe pas, veuillez réessayer");
                            posit = Integer.parseInt(sc.nextLine()) - 1;
                        }
                        System.out.println("Etes-vous sur de vouloir supprimer cette tache ? Tapez 1 pour oui, 2 pour non");
                        int conf = Integer.parseInt(sc.nextLine());
                        while (!(conf == 1 || conf == 2)) {
                            System.out.println("Ce choix n'est pas parmis les propositions");
                            conf = Integer.parseInt(sc.nextLine());
                        }
                        if (conf == 1) {
                            taches.remove(posit);
                        }
                    }
                    break;
                default:
                    System.out.println("Ce choix n'est pas dans la liste, reessayez");
            }
        }
        System.out.println(
                "Au revoir, à la prochaine fois !");

    }

}
