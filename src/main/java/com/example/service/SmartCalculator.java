package com.example.service;
import com.example.exception.DivisionByZeroException;
import com.example.exception.ExternalDependencyUnavailableException;

public class SmartCalculator {

    public int reliableDivide(int numerator, int denominator) {
        if (Boolean.getBoolean("app.offline")) {
            throw  new ExternalDependencyUnavailableException("Dış bağımlılık çevrimdışı: 'app.offline=true'");
        }

        if (denominator == 0) {
            throw new DivisionByZeroException("Sıfıra bölme işlemi hatası");
        }

        return numerator / denominator;
    }
}
