/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package promedio;

/**
 *
 * @author USUARIO
 */

import java.util.List;

public class PromedioCalculator {
    
    public double calculateAverage(List<Double> numbers) {

        if (numbers == null || numbers.isEmpty()) {
            throw new IllegalArgumentException("La lista no puede estar vacía");
        }
        
        double sum = 0;
        

        for (Double number : numbers) {
            if (number == null) {
                throw new IllegalArgumentException("La lista contiene valores nulos");
            }
            sum += number;
        }
        

        return sum / numbers.size();
    }
}