public class EstudianteBecado extends Estudiante {
    
    public EstudianteBecado(String nombre, int edad, double nota) {
        super(nombre, edad, nota);
    }

    public String obtenerTipo(){
        return "Becado";
    }
}
