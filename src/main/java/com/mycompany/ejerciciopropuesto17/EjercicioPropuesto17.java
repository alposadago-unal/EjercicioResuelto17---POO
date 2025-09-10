/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejerciciopropuesto17;
import java.util.Scanner;

public class EjercicioPropuesto17 {

    public static void main(String[] args) {
        Scanner Leer = new Scanner(System.in);
        double radio;
        
        System.out.println("Ingrese el radio del círculo: ");
        radio = Leer.nextDouble();
        
        double valor_area = Calculos.Calcular_area(radio);
        double valor_longitud = Calculos.Calcular_longitud(radio);
        
        System.out.println("El valor del área del círculo es de: " + valor_area);
        System.out.println("El valor de la longitud del círculo: " + valor_longitud);
    }
}
