public class EstudianteRegular extends Estudiante {
    
    public EstudianteRegular(String nombre, int edad, double nota) {
        super(nombre, edad, nota);
    }

    public String obtenerTipo(){
        return "Regular";
    }
}
