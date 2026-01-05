package ru.netology.javamvn.java_homework5.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

public class CountMonthVacServiceTest {

    @ParameterizedTest
    @CsvFileSource(files="src/test/resources/freelanceService.csv")
    void shouldCalculateCountMonthVac(int income, int expenses, int threshold, int expected) {
        CountMonthVacService service = new CountMonthVacService();

         int actual = service.calculate(income, expenses, threshold);

         Assertions.assertEquals(expected, actual);

    }
}
