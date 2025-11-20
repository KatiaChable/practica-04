public class App {
    public static void main(String[] args) {

        EmpleadoTiempoCompleto empleado1 = new EmpleadoTiempoCompleto("Diego", "D001", 4000.0, 5, "Comercio");
        EmpleadoFreelance empleado2 = new EmpleadoFreelance("Katia", "KJ01", 170, 50.0);

        System.out.println("Empleado Tiempo Completo:");
        System.out.println("Nombre: " + empleado1.getNombre());
        System.out.println("ID: " + empleado1.getId());
        System.out.println("Salario Base: " + empleado1.getSalarioBase());
        System.out.println("Antiguedad: " + empleado1.getAntiguedad());
        System.out.println("Departamento: " + empleado1.getDepartamento());
        System.out.println("Salario Total: " + empleado1.calcularSalario());
        System.out.println("Bonificación: " + empleado1.calcularBonificación());
        System.out.println("Descuento Seguro: " + empleado1.aplicarDescuentoSeguro());

        System.out.println("\nEmpleado Freelance:");
        System.out.println("Nombre: " + empleado2.getNombre());
        System.out.println("ID: " + empleado2.getId());
        System.out.println("Horas Trabajadas: " + empleado2.getHorasTrabajadas());
        System.out.println("Tarifa por Hora: " + empleado2.getTarifaPorHora());
        System.out.println("Salario Total: " + empleado2.calcularSalario());
        System.out.println("Bonificación: " + empleado2.calcularBonificación());
        System.out.println("Descuento Seguro: " + empleado2.aplicarDescuentoSeguro());
    }
}
