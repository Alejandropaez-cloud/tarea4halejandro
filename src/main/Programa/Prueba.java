package tarea4halejandro.Programa;

import java.time.LocalDate;

import tarea4halejandro.modelo.Animal;
import tarea4halejandro.modelo.Persona;

public class Prueba {
    public static void main(String[] args) {

        // Animal (LocalDate fecha, String Nombre, String tipo, int peso)
        Animal a1 = new Animal(LocalDate.of(2020, 5, 10), "Alberto", "perro", 8000);
        Animal a2 = new Animal(LocalDate.of(2026, 5, 10), "Juan Carlos", "gato", 4500);

        // Persona (String nombre, int edad)
        Persona p1 = new Persona("Pedro", 30);
        Persona p2 = new Persona("Juan", 22);

        // impresión de los animales.
        System.out.println(a1);
        System.out.println(a2);

        // Copia de a2.
        Animal a3 = Animal.clonar(a2);
        System.out.println("La copia de a2 = " + a3);

        // La primera persona derpierta a todos los animales.
        p1.llamar(a1);
        p1.llamar(a2);
        p1.llamar(a3);

        // La segunda persona juega el segundo animal durante 120min.
        p2.juega(a2, 120);
    }
}
