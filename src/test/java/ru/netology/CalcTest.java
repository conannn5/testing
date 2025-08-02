package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class CalcTest {
    Calc sut = new Calc();

    public static Stream<Arguments> testMultiplicationNegativeValueTest() {
        return Stream.of(
                Arguments.of(-2, -3, 6),
                Arguments.of(12, -3, -36),
                Arguments.of(-20, 3, -60),
                Arguments.of(-4, 0, 0)
        );
    }

    public static Stream<Arguments> testDivisionNegativeValueTest() {
        return Stream.of(
                Arguments.of(-21, 7, -3),
                Arguments.of(-30, -3, 10),
                Arguments.of(3, -3, -1)
        );
    }

    @Test
    public void maxValueTest() {
        System.out.println("testSumMaxValue");
        int a = Integer.MAX_VALUE, b = Integer.MAX_VALUE, expected = -2;

        int result = sut.act(a, b, 1);

        Assertions.assertEquals(expected, result);
    }

    @Test
    public void divisionByNegativeValueTest() {
        System.out.println("divisionByNegativeValue");
        int a = -10, b = -5, expected = 2;

        int result = sut.act(a, b, 4);

        Assertions.assertEquals(expected, result);
    }

    @Test
    public void additionByNegativeValueTest() {
        System.out.println("divisionByNegativeValue");
        int a = -10, b = -5, expected = -15;

        int result = sut.act(a, b, 1);

        Assertions.assertEquals(expected, result);
    }

    @Test
    public void divisionByZeroTest() {
        System.out.println("divisionByZero");
        int a = 10, b = 0;
        Class<ArithmeticException> expected = ArithmeticException.class;

        Executable executable = () -> sut.act(a, b, 4);

        Assertions.assertThrows(expected, executable);
    }

    @ParameterizedTest
    @MethodSource
    public void testMultiplicationNegativeValueTest(int a, int b, int expected) {
        System.out.println("testMultiplicationNegativeValue");

        int result = sut.act(a, b, 3);

        Assertions.assertEquals(expected, result);
    }

    @ParameterizedTest
    @MethodSource
    public void testDivisionNegativeValueTest(int a, int b, int expected) {
        System.out.println("testDivisionNegativeValue");

        int result = sut.act(a, b, 4);

        Assertions.assertEquals(expected, result);
    }


}
