public class EmpleadoFreelance extends Empleado implements Beneficiable {
    private int horasTrabajadas;
    private double tarifaHora;

    public EmpleadoFreelance(String nombre, String id, int horasTrabajadas, double tarifaPorHora) {
        super(nombre, id, tarifaPorHora);
        this.horasTrabajadas = horasTrabajadas;
        this.tarifaHora = tarifaPorHora;
    }

    @Override
    public double calcularSalario() {
        return horasTrabajadas * tarifaHora + calcularBonificación();
    }

    @Override
    public double calcularBonificación() {
        if(horasTrabajadas > 160) {
            return horasTrabajadas * tarifaHora * 0.05;
        }else{
            return 0;
        }
    }

    @Override
    public double aplicarDescuentoSeguro() {
        return horasTrabajadas * tarifaHora * 0.03; // 
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public double getTarifaPorHora() {
        return tarifaHora;
    }

    public void setHorasTrabajadas(int horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }

    public void setTarifaPorHora(double tarifaPorHora) {
        this.tarifaHora = tarifaPorHora;
    }
    
}
