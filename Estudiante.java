public abstract class Estudiante extends Persona {
    private double nota;

    public Estudiante(String nombre, int edad, double nota) {
        super(nombre, edad);
        this.nota= nota;
    }

    public double getNota() {
        return this.nota;
    }

    // Método abstracto que cada tipo de estudiante debe implementar
    public abstract String obtenerTipo();

    public void mostrarInfo(){
        System.out.println("Nombre: " + getNombre() + ", Nota: " + this.nota);
    }

    public String obtenerEstado(){
        if( this.nota >= 6){
            return "Aprobado";
        }
        else{
            return "Reprobado";
        }
    }
}
