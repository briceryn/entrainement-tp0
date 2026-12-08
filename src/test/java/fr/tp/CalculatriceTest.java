/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fr.tp;

/**
 *
 * @author Brice
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatriceTest {
    @Test
    public void testAddition(){
        Calculatrice calc = new Calculatrice();
        assertEquals(5,calc.addition(2,3));
    }
    
}
