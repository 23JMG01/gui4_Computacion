/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject1;
import javax.swing.JOptionPane;
/**
 *
 * @author jmuri
 */
public class Mavenproject1 {

    public static void main(String[] args) {
        int opcion;

        do {

            String menu = """
                          
                    MENU PRINCIPAL
                    
                    1. Convertidor de Medidas
                    2. Bienvenida al Usuario
                    3. Salir
                    
                    Seleccione una opción:
                    """;

            opcion = Integer.parseInt(
                    JOptionPane.showInputDialog(menu)
            );

            switch (opcion) {

                case 1:

                    double metros;

                    metros = Double.parseDouble(
                            JOptionPane.showInputDialog(
                                    "Ingrese los metros:"
                            )
                    );

                    double km = metros / 1000;
                    double millas = metros * 0.000621371;
                    double cm = metros * 100;
                    double pies = metros * 3.28084;

                    String resultado = """
                                       
                            RESULTADOS
                                       
                            Kilómetros: %f
                            Millas: %f
                            Centímetros: %f
                            Pies: %f
                            """
                            .formatted(km, millas, cm, pies);

                    JOptionPane.showMessageDialog(
                            null,
                            resultado
                    );

                    break;

                case 2:

                    String nombre;

                    nombre = JOptionPane.showInputDialog(
                            "Ingrese su nombre:"
                    );

                    JOptionPane.showMessageDialog(
                            null,
                            "Bienvenido " + nombre
                    );

                    break;

                case 3:

                    int salir;

                    salir = JOptionPane.showConfirmDialog(
                            null,
                            "¿Desea salir?"
                    );

                    if (salir == JOptionPane.YES_OPTION) {

                        System.exit(0);

                    }

                    break;

                default:

                    JOptionPane.showMessageDialog(
                            null,
                            "Opción inválida"
                    );

            }

        } while (true);

    }
}
