


package ar.com.unpaz.model;

public class Cuenta {
    String titular;
    String numeroCuenta;
    double saldo;

    void depositar(double monto) {
        saldo = saldo + monto;
    }


    public String getTitular() {
        return titular;
    }
    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }
     public double getSaldo() {
        return saldo;
    }
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}
