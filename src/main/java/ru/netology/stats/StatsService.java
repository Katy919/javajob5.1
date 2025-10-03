package ru.netology.stats;

public class StatsService {

    public int sumAllSales(int[] sales) {
        int totalSum = 0; // номер месяца с минимальными продажами среди просмотренных ранее

        for (int i = 0; i < sales.length; i++) {
            totalSum = totalSum + sales[i];
        }
        return totalSum;
    }

    public double averageSalesMonth(int[] sales) {
        double totalSum = 0;

        for (int i = 0; i < sales.length; i++) {
            totalSum = totalSum + sales[i];
        }
        return totalSum / sales.length;
    }

    public int findMaxSales(int[] sales) {
        int peakMonth = 0; // номер месяца с минимальными продажами среди просмотренных ранее

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] > sales[peakMonth]) {
                peakMonth = i;
            }
        }
        return peakMonth + 1; // месяца нумеруются с 1, а индексы массива с 0, нужно сдвинуть ответ на 1
    }

    public int findMinSalesMonth(int[] sales) {
        int minSaleMonth = 0; // номер месяца с минимальными продажами среди просмотренных ранее

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] < sales[minSaleMonth]) {// значит, в рассматриваемом i-м месяце продаж меньше
                minSaleMonth = i; // запомним его как минимальный
            }
        }
        return minSaleMonth + 1;
    }

    public int countMonthBelowAverage(int[] sales) {
        int average = countMonthBelowAverage(sales);
        int count = 0;// номер месяца с минимальными продажами среди просмотренных ранее

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] > average) {
                count++;
            }
        }
        return count;
    }

    public int countMonthAboveAverage(int[] sales) {
        int average = countMonthAboveAverage(sales);
        int count = 0;// номер месяца с минимальными продажами среди просмотренных ранее

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] < average) {
                count++;
            }
        }
        return count;
    }
}


