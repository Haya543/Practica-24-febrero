package com.iteso.CuentaBancaria;

public class TestCuentaBancaria {
    public static void main(String[] args) {
        CuentaBancaria cuenta1 = new CuentaBancaria("987654321", "Grace Hopper", 1000.00);
        System.out.println(cuenta1);

        cuenta1.deposito(150.50);

        if (!cuenta1.retiro(1500.00)){
            System.out.println("Fondos insuficientes");
        }

        if (cuenta1.retiro(120.00)){
            System.out.println(cuenta1);
        }
    }
}
