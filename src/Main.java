//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Mascota m1 = new Mascota("m", 2, 5);

        int opcion;

        do {
            System.out.println("1. Mostrar ficha");
            System.out.println("2. Cumplir años");
            System.out.println("3. Engordar");
            System.out.println("4. Adelgazar");
            System.out.println("5. Enfermar");
            System.out.println("6. Recuperar salud");
            System.out.println("0. Salir");
            opcion = sc.nextInt();

            if (opcion == 1) {
                m1.mostrarFicha();
            }
            if (opcion == 2) {
                m1.cumplirAnios();
            }
            if (opcion == 3) {
                m1.peso();
            }
            if (opcion == 4) {
                m1.engordar();
            }
            if (opcion == 5) {
                m1.enfermar();
            }
            if (opcion == 6) {
                m1.recuperarSalud();
            }

        } while (opcion != 0);

    }
}