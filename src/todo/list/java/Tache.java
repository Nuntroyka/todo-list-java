/*
 * GAGNON Alban, Groupe D, 2A
 */
package todo.list.java;

public class Tache {

    private String texte;
    private boolean etat;

    public Tache(String texte) {

        this.texte = texte;

        this.etat = false;
    }

    public void check() {
        if (!etat) {
            etat = true;
        } else {
            System.out.println("Cette tache a deja ete completee");
        }
    }

    public void uncheck() {
        if (etat) {
            etat = false;
        } else {
            System.out.println("Cette tache n'a pas encore ete completee");
        }
    }

    public boolean isFaite() {
        return etat;
    }

    public String getTexte() {
        return texte;
    }

    @Override
    public String toString() {
        if (etat) {
            return "La tache : " + texte + " est terminee";
        } else {
            return "La tache : " + texte + " n'est pas encore terminee";
        }
    }
}
