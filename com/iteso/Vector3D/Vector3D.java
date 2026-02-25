package com.iteso.Vector3D;

import java.util.Objects;
import java.util.Vector;

public class Vector3D {
    private double x,y,z;

    public Vector3D(double x, double y, double z){
        setComponentes(x, y, z);
    }

    public void setComponentes(double x, double y, double z){
        if(x >= 0){
            this.x = x;
        } else {
            this.x = 1;
        }

        if(y >= 0){
            this.y = y;
        } else {
            this.y = 1;
        }

        if(z >= 0){
            this.z = x;
        } else {
            this.z = 1;
        }
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getZ() {
        return z;
    }

    public double getMagnitud(){
        double magnitud = Math.sqrt((Math.pow(this.x,2)+(Math.pow(this.y,2))+(Math.pow(this.z,2))));
        return magnitud;
    }

    public Vector3D sumar(Vector3D vec2){
        return new Vector3D(this.x + vec2.getX(), this.y + vec2.getY(), this.z + vec2.getZ());
    }

    public double productoPunto(Vector3D vec3){
        return (this.x * vec3.getX() + this.y * vec3.getY() + this.x * vec3.getZ());
    }

    public Vector3D normalizar(){
        return new Vector3D(this.x / getMagnitud(), this.y / getMagnitud(), this.z / getMagnitud());
    }

    public Vector3D productoCruz(Vector3D vec4){
        return new Vector3D(this.y * vec4.getZ() - this.z * vec4.getY(),
                            this.z * vec4.getX() - this.x * vec4.getZ(),
                            this.x * vec4.getY() - this.y * vec4.getX());
    }

    @Override
    public String toString() {
        return String.format("Vector %.1f %.1f %.1f", getX(), getY(), getZ());
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Vector3D vector3D = (Vector3D) o;
        return Double.compare(x, vector3D.x) == 0 && Double.compare(y, vector3D.y) == 0 && Double.compare(z, vector3D.z) == 0;
    }
}
