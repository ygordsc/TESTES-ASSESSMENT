package org.infnet.testesassessment.MathFunctions;

import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import net.jqwik.api.constraints.IntRange;
import net.jqwik.api.constraints.Size;

import java.util.Arrays;
import java.util.OptionalInt;

import static org.infnet.testesassessment.MathFunctions.MathFunctions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MathFunctionsTest {

    @Property
    public void testaMultiplicacaoPorDois (@ForAll @IntRange(max = (Integer.MAX_VALUE / 2)) int number) {
        int result = multiplyByTwo(number);
        assertEquals(number * 2, result);
    }

    @Property
    public boolean testaSeResultadoSuperaValor (@ForAll @IntRange(max = (Integer.MAX_VALUE / 2)) int number) {
        int result = multiplyByTwo(number);
        return result >= number;
    }

    @Property
    public boolean testaParidadeDoParametroEResultado (@ForAll @IntRange(max = (Integer.MAX_VALUE / 2)) int number) {
        int result = multiplyByTwo(number);
        if (number % 2 == 0) {
            return result % 2 == 0;
        } else {
            return true;
        }
    }

    @Property
    public boolean testaSeTodosElementosSaoMultiplos (@ForAll @IntRange(min = 2, max = Integer.MAX_VALUE / 20) int number, @ForAll @IntRange(max = 20) int limit) {
        int[] lista = generateMultiplicationTable(number, limit);
        for (int i = 0; i < lista.length; i++) {
            if (lista[i] % number != 0) {
                return false;
            }
        }
        return true;
    }

    @Property
    public boolean testaDivisoresDoNumeroPrimo (@ForAll @IntRange int number) {
        if (isPrime(number)) {
            for (int i = 2; i < number; i++) {
                if (number % i == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    @Property
    public boolean testaSeResultadoEstaNoRangeEsperado (@ForAll @IntRange @Size(min = 1) int[] intArray) {
        double media = calculateAverage(intArray);
        OptionalInt maiorValor = Arrays.stream(intArray).max();
        OptionalInt menorValor = Arrays.stream(intArray).min();

        if (media <= maiorValor.getAsInt() && media >= menorValor.getAsInt()) {
            return true;
        }
        return false;
    }
}
