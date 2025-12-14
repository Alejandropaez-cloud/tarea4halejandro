package tarea4halejandro.modelo;

public class Persona {
    
    // Atributos encapsulados.
    private String nombre;
    private int edad;

    // Constructor por defecto.
    public Persona(){
        this.edad = 0;
        this.nombre = "x";
    }
    // Construtor parametrizado.
    public Persona (String nombre, int edad){
        this.edad = edad;
        this.nombre = nombre;

    }
    // Métodos.
    // LLamar.
    public void llamar (Animal pet){
        pet.despertar();
    }
    // Alimentar.
    public void alimentar (Animal pet, int cantidadGramos){
        pet.comer(cantidadGramos);
    }
    // Jugar (excepciones).
    public void jugar (Animal pet, int cantidadMinutos){
        try {
            pet.jugar(cantidadMinutos);
        } catch (IllegalArgumentException e) {
            // Si hay excepción jugara el maximmo permitido es decir 180 min
            pet.jugar(180);
        }
    }
    
    // Métodos toString().
    @Override
    public String toString() {
        return "Persona [nombre=" + nombre + ", edad=" + edad + "]";
    }
    
}
