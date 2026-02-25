package com.iteso.LeyGravitacionUniversal;

public class TestFisica {
    public static void main(String[] args) {
        LeyGravitacionUniversal fuerzaTierraLuna = new LeyGravitacionUniversal(5.972e24, 7.347e22, 3.844e8);

        double resultadoTL = fuerzaTierraLuna.getFuerza();
        System.out.printf("La fuerza de atraccion entre la tierra y la Luna es de %.3e N\n",resultadoTL);

        LeyGravitacionUniversal fuerzaSolTierra = new LeyGravitacionUniversal(1.989e30, 5.972e24, 1.496e11);

        double resultadoST = fuerzaSolTierra.getFuerza();
        System.out.printf("La fuerza de atraccion entre la tierra y el sol es de %.3e N\n",resultadoST);
        System.out.println(fuerzaSolTierra);
    }
}
