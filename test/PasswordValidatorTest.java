/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */

import password.PasswordValidator;
import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.Before;

public class PasswordValidatorTest {
    
    private PasswordValidator validator;
    
    @Before
    public void setUp() {
        validator = new PasswordValidator();
    }
    
    @Test
    public void testContrasenaValida() {

        assertTrue(validator.isValidPassword("Password1"));
    }
    
    @Test
    public void testSinMayusculas() {

        assertFalse(validator.isValidPassword("password1"));
    }
    
    @Test
    public void testSinNumeros() {

        assertFalse(validator.isValidPassword("Password"));
    }
    
    @Test
    public void testMuyCorta() {

        assertFalse(validator.isValidPassword("pas1"));
    }
    
    @Test
    public void testCadenaVacia() {
        
        assertFalse(validator.isValidPassword(""));
    }
}
