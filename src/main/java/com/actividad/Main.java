package com.actividad;

public class Main {
    public static void main(String[] args) {

        Auto auto1 = new Auto();
                auto1.marca = "bmw";
                auto1.modelo = 1970;
                auto1.color = "verde";
                auto1.nivelCombustible = "alto";
                
               
        System.out.println("\n--- Auto 1 ---");
        auto1.mostrarInformacion();
                auto1.encender();
                auto1.acelerar(60);

        Auto auto2 = new Auto();
                auto2.marca = "Toyota";
                auto2.modelo = 1960;
                auto2.color = "Gris Oscuro";
                auto2.nivelCombustible = "medio";

        System.out.println("\n--- auto 2 ---");
        auto2.mostrarInformacion();
                auto2.encender();
                auto2.acelerar(40);
                auto2.frenar();
                auto2.apagar();

    }
}