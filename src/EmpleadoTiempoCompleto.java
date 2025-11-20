public class EmpleadoTiempoCompleto extends Empleado implements Beneficiable {
    private int antiguedad;
    private String departamento;

    public EmpleadoTiempoCompleto(String nombre, String id, double salarioBase, int antiguedad, String departamento) {
        super(nombre, id, salarioBase);
        this.antiguedad = antiguedad;
        this.departamento = departamento;
    }

    @Override
    public double calcularSalario() {
        return getSalarioBase() + calcularBonificación();
    }

    @Override
    public double calcularBonificación() {
        return getSalarioBase() * 0.10 * antiguedad; 
    }

    @Override
    public double aplicarDescuentoSeguro() {
        return calcularSalario() * 0.05; 
    }

    public int getAntiguedad() {
        return antiguedad;
    }

    public String getDepartamento() {
        return departamento;
    }
    public void setAntiguedad(int antiguedad) {
        this.antiguedad = antiguedad;
    }
    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
}


    

    

