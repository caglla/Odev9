package com.example.service;
import com.example.exception.DivisionByZeroException;
import com.example.exception.ExternalDependencyUnavailableException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SmartCalculatorTest {
    SmartCalculator calculator = new SmartCalculator();

    @AfterEach
    void tearDown() {
        System.clearProperty("app.offline");
    }

    @Test
    @DisplayName("0'a bölme durumunda DivisionByZeroException fırlatılır")
    void divisionByZero_throwsCustomException() {
        DivisionByZeroException ex = assertThrows(DivisionByZeroException.class,
                () -> calculator.reliableDivide(10, 0));
        assertEquals("Sıfıra bölme işlemi hatası", ex.getMessage());
    }

    @Test
    @DisplayName("Dış faktör aktifken ExternalDependencyUnavailableException fırlatılır")
    void offlineMode_throwsExternalDependencyUnavailableException() {
        System.setProperty("app.offline", "true");
        assertThrows(ExternalDependencyUnavailableException.class,
                () -> calculator.reliableDivide(10, 2));
    }

    @Test
    @DisplayName("Normal durumda doğru bölüm döner")
    void normalDivision_returnsResult() {
        int result = calculator.reliableDivide(20, 5);
        assertEquals(4, result);
    }
}
