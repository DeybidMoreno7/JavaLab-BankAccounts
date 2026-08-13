public class CuentaCorriente extends CuentaBancaria{

    private double comisionPorTransaccion;
    private double limiteSobregiro;

    public CuentaCorriente(String numeroCuenta, String titular, double saldo, double comisionPorTransaccion, double limiteSobregiro) {
        super(numeroCuenta, titular, saldo);
        this.comisionPorTransaccion = comisionPorTransaccion;
        this.limiteSobregiro = limiteSobregiro;
    }

    @Override
    public String describir(){
        return super.describir() + "\nComision por transacción: [$"+comisionPorTransaccion+"]";
    }

    @Override
    public double calcularComision(){
        return comisionPorTransaccion;
    }

    @Override
    public void realizarRetiro(double monto){
        double saldoResultante = saldo - monto - comisionPorTransaccion;
        if(saldoResultante<((-1)*limiteSobregiro)){
            System.out.println("El Retiro no es posible [ El saldo resultante ("+saldoResultante+") es menor al limite sobregiro ("+((-1)*limiteSobregiro)+") ]");
        }else{
            saldo = saldoResultante;
            setSaldo(saldo);
        }
    }

}
