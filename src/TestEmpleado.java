public class TestEmpleado {

    public static void main(String[] args) {
        //Hacemos el main

        Gerente gerente = new Gerente("Laura", 2500, "Dirección", 500);

        Desarrollador desarrollador =
                new Desarrollador("Pablo", 1900, "Informática", "Java");

        System.out.println("GERENTE");
        gerente.mostrarInformacion();

        System.out.println("\nDESARROLLADOR");
        desarrollador.mostrarInformacion();
    }
}
