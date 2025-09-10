/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciopropuesto17;

public class Calculos {
    static double Calcular_area(double radio){
        double valor_area = Math.PI * Math.pow(radio, 2);
        return valor_area;
    }
    
    static double Calcular_longitud(double radio){
        double valor_longitud = Math.PI * radio * 2;
        return valor_longitud;
    }
}
