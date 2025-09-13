package org.example;

public class CuentaBancaria {
    private double saldo;

    public CuentaBancaria() {
       this.saldo = 0.0;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
        } else {
            System.out.println("El monto a depositar debe ser mayor que 0.");
        }
    }

    public void retirar(double monto) {
     if (monto > 0 && monto <= saldo) {
           saldo -= monto;
      } else {
           System.out.println("Saldo insuficiente o monto inválido.");
       }
    }

    public double getSaldo() {
        return saldo;
   }
}
