//Creamos una clase que extiende de Empleado
public class Desarrollador extends Empleado {
    //Creamos una variable y el constructor
    private String lenguajeProgramacion;

    public Desarrollador(String nombre, double salario, String departamento,
                         String lenguajeProgramacion) {
        super(nombre, salario, departamento);
        this.lenguajeProgramacion = lenguajeProgramacion;
    }
    //Creamos el metodo de mostrar
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Lenguaje: " + lenguajeProgramacion);
    }
}
