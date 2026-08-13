public class CuentaAhorros extends CuentaBancaria{

    private double tasaInteresMensual;
    private double saldoMinimo;

    public CuentaAhorros(String numeroCuenta, String titular, double saldo, double tasaInteresMensual, double saldoMinimo) {
        super(numeroCuenta, titular, saldo);
        this.tasaInteresMensual = tasaInteresMensual;
        this.saldoMinimo = saldoMinimo;
    }
    @Override
    public String describir(){
        return super.describir() + "\nTasa mensual: "+"["+this.tasaInteresMensual+"]%";
    }
    @Override
    public double calcularComision(){
        if(saldo>= saldoMinimo){
            return 0.0;
        }else{
            return 12000.0;
        }
    }
    public void realizarRetiro(double monto, boolean esUrgente){
        double saldoResultante = saldo - monto;
        double saldoActual = saldo;
        setSaldo(saldoResultante);
        double comision = calcularComision();
        if(esUrgente && saldoResultante<saldoMinimo){
            saldo = saldoActual- monto - comision;
            setSaldo(saldo);
        }
    }
    public double calcularInteresDelMes(){
        return getSaldo() * (tasaInteresMensual / 100);
    }
}
