/*
 * GAGNON Alban, Groupe D, 2A
 */
package todo.list.java;

public class TodoListJava {

    public static void main(String[] args) {
        Tache t1 = new Tache("acheter du pain");
        t1.check();
        t1.uncheck();
        t1.uncheck();
        System.out.println(t1.toString());
        t1.check();
        t1.check();
        System.out.println(t1.toString());
    }

}
