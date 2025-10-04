package ru.netology.stats;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StatsServiceTest {

    @Test
    public void shouldCalculateSumAllSales() {
        StatsService service = new StatsService();

        long[] month = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

        long expected = 180;
        long actual = service.sumAllSales(month);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldCalculateAverageSalesMonth() {
        StatsService service = new StatsService();

        long[] month = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

        double expected = (8 + 15 + 13 + 15 + 17 + 20 + 19 + 20 + 7 + 14 + 14 + 18) / 12.0;

        double actual = service.averageSalesMonth(month);

        Assertions.assertEquals(expected, actual, 0.01);
    }

    @Test
    public void shouldFindMaxSalesMonth() {
        StatsService service = new StatsService();

        long[] month = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        int expected = 8;//проверила

        int actual = service.findMaxSalesMonth(month);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldFindMinSalesMonth() {
        StatsService service = new StatsService();

        long[] month = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};//проверила
        int expected = 9;

        int actual = service.findMinSalesMonth(month);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldFindLastMonthAboveAverage() {
        StatsService service = new StatsService();

        long[] month = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

        int expected = 5;
        int actual = service.findLastMonthAboveAverage(month);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldFindLastMonthBelowAverage() {
        StatsService service = new StatsService();

        long[] month = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

        int expected = 5;
        int actual = service.findLastMonthBelowAverage(month);

        Assertions.assertEquals(expected, actual);
    }
}
