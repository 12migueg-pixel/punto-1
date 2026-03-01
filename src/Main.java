//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);



        int opcion;



        List<Mascota> lstlista = new ArrayList<>();
        int op = 0;

        do {

            System.out.println("1. Crear  ficha");
            System.out.println("2. Moatra LIsta");
            System.out.println("3. Salir");
            System.out.println("4. Selecciona una opcion ");

            opcion = sc.nextInt();


            switch (opcion){
                case 1:
                    System.out.println("1. CREAR FICHA");

                    System.out.println("INGRESE EL NOMBRE ");
                    String nombre = sc.next();

                    System.out.println("INGRESE LA ESPECIE");
                    String especie = sc.next();

                    System.out.println("INGRESAR LA EDAD");
                    int edad = Integer.parseInt(sc.next());

                    System.out.println("INGRESAR EL PESO");
                    double peso = Double.parseDouble(sc.next());

                    Mascota md1 = new Mascota(nombre, especie, edad,peso);
                    lstlista.add(md1);
                    break;

                case 2:
                    for (Mascota m : lstlista){
                        System.out.println(m);
                    }
                    break;

                case 3:
                    String nombre1;
                    System.out.println("ingrese el nombre de la mascota ");
                    nombre1 = sc.next();

                    if (lstlista.isEmpty()) {
                        System.out.println("LA LSITA NO TIENE ELEMENTOS ");

                    }

                    Mascota md2 = null;

                    for (Mascota m: lstlista){
                        if(m.getNombre().equalsIgnoreCase(nombre1)){
                            md2 = m;
                            System.out.println(md2.toString());
                        }
                    }
                case 4:
                    System.out.println(" saliendo del sistema..... ");
                    break;

                default:
                    System.out.println("opcion invalida");
            }




        } while (opcion != 4);

        sc.close();

    }
}