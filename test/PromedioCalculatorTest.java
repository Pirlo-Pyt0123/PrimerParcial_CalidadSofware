/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */


import promedio.PromedioCalculator;
import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.Before;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class PromedioCalculatorTest {
    
    private PromedioCalculator calculator;
    
    @Before
    public void setUp() {
        calculator = new PromedioCalculator();
    }
    
    @Test
    public void testListaEnterosPositivos() {

        List<Double> numeros = Arrays.asList(10.0, 20.0, 30.0, 40.0);
        double resultado = calculator.calculateAverage(numeros);
        assertEquals(25.0, resultado, 0.001);
    }
    
    @Test
    public void testListaNumerosNegativos() {

        List<Double> numeros = Arrays.asList(-10.0, -20.0, -30.0);
        double resultado = calculator.calculateAverage(numeros);
        assertEquals(-20.0, resultado, 0.001);
    }
    
    @Test
    public void testListaMixta() {
        
        List<Double> numeros = Arrays.asList(5.0, -5.0, 10.0, 10.0);
        double resultado = calculator.calculateAverage(numeros);
        assertEquals(5.0, resultado, 0.001);
    }
    
    @Test
    public void testListaUnSoloElemento() {

        List<Double> numeros = Arrays.asList(100.0);
        double resultado = calculator.calculateAverage(numeros);
        assertEquals(100.0, resultado, 0.001);
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testListaVaciaLanzaExcepcion() {

        List<Double> numeros = Collections.emptyList();
        calculator.calculateAverage(numeros);
    }
}
