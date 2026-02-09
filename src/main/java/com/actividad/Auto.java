package com.actividad;

public class Auto {
    public String marca;
    public int modelo;
    public String color;
    public String nivelCombustible;

    public void acelerar(int velocidad){
        System.out.println("el " + marca  + " está acelerando a " + velocidad + "km/h");

    }

    public void frenar(){
        System.out.println("el " + marca + " frena de golpe");
        
    }

    public void encender(){
        System.out.println("el " + marca + " está encendido");
        
    }

    public void apagar(){
        System.out.println("el " + marca + " se apago");
        
    }

    public void mostrarInformacion(){
        System.out.println("Marca: " + marca);
        System.out.println("modelo: " + modelo);
        System.out.println("el color del carro es: " + color);
        System.out.println("nivel del combustible: " + nivelCombustible);
        
        
    }

}

