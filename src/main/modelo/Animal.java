package tarea4halejandro.modelo;

import java.time.LocalDate;

public class Animal {

   
    // ATRIBUTOS (encapsulados)
    private LocalDate fechaNacimiento;
    private String nombre;
    private String tipo;
    private String estado;
    private int peso;

    // Declaramos y aplicamos los tipos de animales que pueden ser
    private static final String[] ARRAYTIPOANIMAL = { "gato", "perro", "lagarto", "cobaya", "periquito" };

    // Declaramos y aplicamos los estados en los que podría estar el animal
    private static final String[] ARRAYESTADOANIMAL = { "comiendo", "durmiendo", "reposando", "jugando" };

    // CONSTRCTORES.

    // Constructor (por defecto) -->  No tiene parámetros, hay valores a las variables.
    public Animal() {

        this.fechaNacimiento = LocalDate.now();     // El método LocalDate.now --> fecha actual.
        this.nombre = "Ricardo";                    // Ricardo es un tipo de nombre.
        this.peso = 1000;                           // 1kg
        this.tipo = "gato";                         // gato es un valor del array 
        this.estado = "reposando";                  // reposando es un valor del array.

    }

    

    // Constructor parametrizado. --> Si tiene parámetros, no hay variables a dichas variables.
    public Animal(LocalDate fecha, String nombre, int peso, String tipo) {
        

        // Fecha anterior 1/1/2000 ni posterior a la fecha actual.
        // tipo debe de ser uno de los permitidos
        // peso entre 10 y 100000
        // Lo primero es controlar los parámetros y lanzar las posibles excepciones
        if (fecha.isBefore(LocalDate.of(2000, 1, 1)) || fecha.isAfter(LocalDate.now())) {

            throw new IllegalArgumentException("La fecha introducida no es válida.");
        } 
        if (peso < 0 || peso > 100000) {

            throw new IllegalArgumentException("El peso no vale.");
            
        }
        if (!tipoValido(tipo)) {
            
            throw new IllegalArgumentException("El tipo de animal no puedar ser ese.");
            
        }
        // Ahora inicializo los atributos.
        this.fechaNacimiento = fecha;
        this.nombre = nombre;
        this.peso = peso;
        this.estado = "reposando";
        this.tipo = tipo;


    }

    // El método de acontinuacion se denomina auxiliar ya que solo lo voy a usar en mi clase Animal.
    // No va a ser posible su uso en otras clases.

    private boolean tipoValido(String tipo){
        for (String gruardarDatosArray : ARRAYTIPOANIMAL){
            if (tipo.equalsIgnoreCase(gruardarDatosArray)) {
                return true;

                
            }
        }
        return false;
    }

    // Constructor copia --> Crea un objeto nuevo copiando los valores de otro objeto del mismo tipo.
    public Animal(Animal otro){

        this.fechaNacimiento = otro.fechaNacimiento;
        this.nombre = otro.nombre;
        this.tipo = otro.tipo;
        this.peso = otro.peso;
        this.estado = otro.estado;

        /*
        Ejemplo de como se usa el constructor copia:
        creamos un nuevo objeto.
        Animal a1 = new Animal("Luna", "perro", 5000)
        Animal a2 = new Animal (a1) <-- Constructor copio.
        Basicamente en el caso de arriba lo que hemos hecho a sido crear dos objetos pero 
        al segundo objeto le ponemos el mismo valor de arriba, asi estamos creando dos objetos 
        
        */

    }
    
    

    
    // Métodos getters y setters.
    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }



    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }



    public String getNombre() {
        return nombre;
    }



    public void setNombre(String nombre) {
        this.nombre = nombre;
    }



    public String getTipo() {
        return tipo;
    }



    public void setTipo(String tipo) {
        this.tipo = tipo;
    }



    public String getEstado() {
        return estado;
    }



    public void setEstado(String estado) {
        this.estado = estado;
    }



    public int getpeso() {
        return peso;
    }



    public void setpeso(int peso) {
        this.peso = peso;
    }


    // Método toString.
    @Override
    public String toString() {
        return "Animal [fechaNacimiento=" + fechaNacimiento + ", nombre=" + nombre + ", tipo=" + tipo + ", estado="
                + estado + ", peso=" + peso + "]";
    }
    

    // Método comer(double cantidadgramos)
    public void comer (double cantidadgramos){
        if (cantidadgramos < 0) {
            cantidadgramos = Math.abs(cantidadgramos);          // Math.abs -->  Si el parámetro es negativo se considera como positivo.
        }
        this.peso += cantidadgramos;                            //  Incrementará el peso del animal, aumentándolo según el parámetro indicado en cantidad.
    }

    // Método dormir ()
    public void dormir(){
        this.estado = "durmiendo";  
    }

    //Método despertar()
    public void despertar(){
        this.estado = "despierto";
    }

    // Método descansar()
    public void descansar(){
        this.estado = "reposando";
    }
     
    // Método jugar()
    public void jugar(int cantidadMinutos){
        if (cantidadMinutos < 0) {
            cantidadMinutos = Math.abs(cantidadMinutos);                // tiempo negativo --> se convierte en positivo.
        }
        if (cantidadMinutos > 180) {
            throw new IllegalArgumentException("Un animal no puede jugar más de 180 min");          // mas de 180 min lanzaa una excepción
        }
        this.estado = "jugando";

        if (cantidadMinutos < 30) {
            this.peso -= this.peso * 0.10;                              //piede el 10% del peso por estar menos de 30 min
                       
        } else {
            int bloques  = cantidadMinutos/30;
            this.peso-= this.peso * (0.20 * bloques);                   // Cada 30 min pierde 20%
        }


    }
    
    // Método clonar ( Animal pet )

    public static Animal clonar (Animal pet){
        if (pet == null) {
            throw new NullPointerException("No hay animal a clonar.");
        }
        return new Animal(pet);
    }
}
