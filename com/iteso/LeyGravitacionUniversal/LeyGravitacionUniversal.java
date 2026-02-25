package com.iteso.LeyGravitacionUniversal;

public class LeyGravitacionUniversal {
    private double masa1, masa2, distancia, fuerza;
    private final double G = 6.67430e-11;

    public LeyGravitacionUniversal(double masa1, double masa2, double distancia){
        setValores(masa1, masa2 ,distancia);
    }

    public void setValores(double masa1, double masa2, double distancia){
        if(masa1 > 0){
            this.masa1 = masa1;
        } else {
            this.masa1 = 1;
        }
        if(masa2 > 0){
            this.masa2 = masa2;
        } else {
            this.masa2 = 1;
        }
        if(distancia > 0){
            this.distancia = distancia;
        } else {
            this.distancia = 1;
        }

        this.fuerza = calcularFuerza(this.masa1, this.masa2, this.distancia);
    }

    public double getMasa1() {
        return masa1;
    }

    public double getMasa2() {
        return masa2;
    }

    public double getDistancia() {
        return distancia;
    }

    public double getFuerza(){
        return this.fuerza;
    }

    public double calcularFuerza(double masa1, double masa2, double distancia){
        return G * (this.masa1 * this.masa2) / Math.pow(distancia,2);
    }

    @Override
    public String toString() {
        return String.format("Calculo Fg m1: %.3e kg, m2: %.3e kg, r: %.3e m -> F: %.3e", getMasa1(), getMasa2(), getDistancia(), getFuerza());
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        LeyGravitacionUniversal that = (LeyGravitacionUniversal) o;
        return Double.compare(masa1, that.masa1) == 0 && Double.compare(masa2, that.masa2) == 0 && Double.compare(distancia, that.distancia) == 0;
    }

}
