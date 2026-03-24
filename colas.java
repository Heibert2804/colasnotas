import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class colas{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<Integer> c = new LinkedList<>();
        boolean continuar = true;
        while (continuar) {
            //c.offer((int)(Math.random()*200+1));
            System.out.println("Ingrese el numero");
            c.offer(sc.nextInt());
            System.out.println("Desea continuar? 1)si 2)no1");
            int opt = sc.nextInt();
            if (opt ==2){
                System.out.println("Hasta luego");
                continuar = false;
            }
        }
        System.out.println(c);
        System.out.println("tope: "+c.peek());
        System.out.println("Eliminemos el tope");
        c.remove();
        System.out.println(c);
    }
     public Queue<Integer> ModificarPila(Queue<Integer> p, int numero) {
        Queue<Integer> Auxp = new LinkedList<>();
        int n = p.size();
        for (int i = 0; i < n; i++) {
            if (p.peek().equals(numero)) {
                p.remove();
            } else {
                Auxp.offer(p.remove());
            }
        }
        for (int i = 0; i < n; i++) {
            p.offer(Auxp.remove());
        }
        return p;

    }
}