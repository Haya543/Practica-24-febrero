package com.iteso.CuentaBancaria;

public class CuentaBancaria {

    private String numeroDeCuenta;
    private String nombreTitular;
    private double saldo;

    //Constructor
    public CuentaBancaria(String numeroDeCuenta, String nombreTitular, double saldo) {
        setNombreTitular(nombreTitular);
        setSaldo(saldo);
        setNumeroDeCuenta(numeroDeCuenta);
    }

    public CuentaBancaria() {
    }

    //sets & gets
    public void setNombreTitular(String nombreTitular) {
        this.nombreTitular = nombreTitular;
    }

    public void setNumeroDeCuenta(String numeroDeCuenta) {
        this.numeroDeCuenta = numeroDeCuenta;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getNombreTitular() {
        return nombreTitular;
    }

    public String getNumeroDeCuenta() {
        return numeroDeCuenta;
    }

    public boolean deposito(double monto){
        if(monto > 0){
            double total = getSaldo() + monto;
            setSaldo(total);
            return true;
        } else {
            return false;
        }
    }

    public boolean retiro(double monto){
        if (monto <= getSaldo()){
            double total = getSaldo() - monto;
            setSaldo(total);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String toString() {
        return String.format("Cuenta: %s    | Titualar: %s  | Saldo: %.2f", getNumeroDeCuenta(), getNombreTitular(), getSaldo());
    }
}

