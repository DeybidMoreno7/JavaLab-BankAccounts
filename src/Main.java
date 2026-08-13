//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CuentaBancaria cuentaAhorros = new CuentaAhorros("123456","Santiago",1000000.0, 0.5,500000.0);
        CuentaBancaria cuentaCorriente = new CuentaCorriente("789123", "Jairo", 800000.0,5000.0,300000.0);
        CuentaBancaria cuentaInversion = new CuentaInversion("211025", "FMV", 2000000.0,8.0,12,50000.0);

        System.out.println(cuentaAhorros.describir());
        System.out.println(cuentaCorriente.describir());
        System.out.println(cuentaInversion.describir());

        System.out.println("Comision Ahorros: "+cuentaAhorros.calcularComision());
        System.out.println("Comision Corriente: "+cuentaCorriente.calcularComision());
        System.out.println("Comision Inversión: "+cuentaInversion.calcularComision());

        cuentaAhorros.realizarRetiro(500000.0);
        cuentaCorriente.realizarRetiro(500000.0);
        cuentaInversion.realizarRetiro(500000.0);

        System.out.println("Saldo Ahorros: "+cuentaAhorros.getSaldo());
        System.out.println("Saldo Corriente: "+cuentaCorriente.getSaldo());
        System.out.println("Saldo Inversion: "+cuentaInversion.getSaldo());


    }
}