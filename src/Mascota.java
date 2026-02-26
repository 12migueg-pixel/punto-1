public class Mascota {
    private String nombre;
    private int edad;
    double peso;
    private boolean saludable;

    public Mascota(String nombre, int edad, double peso) {
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
        this.saludable = true; // empieza saludable
    }

    public int cumplirAnios() {
        edad++;
        return 0;
    }

    public int engordar() {
        peso++;
        return 0;
    }

    public int adelgazar() {
        peso--;
        return 0;
    }

    public enfermo () {
        saludable = false;
    }

    public void recuperarSalud() {
        saludable = true;
    }

    public void mostrarFicha() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Peso: " + peso);
        System.out.println("Saludable: " + saludable);
        System.out.println("----------------------");
    }

    public void peso() {
    }
}
