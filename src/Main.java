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


            switch (op){
                case 1:
                    System.out.println("1. CREAR FICHA");

                    System.out.println("INGRESE EL NOMBRE ");
                    String nombre = sc.next();

                    System.out.println("INGRESE LA ESPECIE");
                    String especie = sc.next();

                    System.out.println("INGRESAR LA EDAD");
                    String edad = sc.next();

                    System.out.println("INGRESAR EL PESO");
                    String peso = sc.next();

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
            }




        } while (opcion != 7);

    }
}