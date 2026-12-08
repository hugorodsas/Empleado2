//Creamos una clase que extiende de Empleado
public class Gerente extends Empleado {
    //Creamos la variable y el constructor
    private double bono;

    public Gerente(String nombre, double salario, String departamento, double bono) {
        super(nombre, salario, departamento);
        this.bono = bono;
    }
    //Creamos los metodos de calcular y mostrar
    public double calcularSalarioTotal() {
        return getSalario() + bono;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Bono: " + bono);
        System.out.println("Salario total: " + calcularSalarioTotal());
    }
}
