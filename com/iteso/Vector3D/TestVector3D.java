package com.iteso.Vector3D;

public class TestVector3D {
    public static void main(String[] args) {
        Vector3D i = new Vector3D(1, 0, 0);
        Vector3D j = new Vector3D(0, 1, 0);
        Vector3D vA = new Vector3D(2, -3, 5);

        double magnitud_vA = vA.getMagnitud();
        System.out.println(magnitud_vA);

        double productoPunto_vA_j = vA.productoPunto(j);
        System.out.println(productoPunto_vA_j);

        Vector3D k = i.productoCruz(j);
        System.out.println(k);

        Vector3D vCruz = vA.productoCruz(i);
        System.out.println(vCruz);

        Vector3D vNormal = vA.normalizar();
        System.out.println(vNormal);
        System.out.println(vNormal.getMagnitud());

        Vector3D vCopia = new Vector3D(2,-3,5);
        if(vCopia.equals(vA)){
            System.out.println("Validación exitosa: vA y vCopia son el mismo vector");
        }
    }
}
