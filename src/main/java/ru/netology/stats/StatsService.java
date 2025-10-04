package ru.netology.stats;

public class StatsService {

    public long sumAllSales(long[] sales) {
        long totalSum = 0; // номер месяца с минимальными продажами среди просмотренных ранее

        for (int i = 0; i < sales.length; i++) {
            totalSum = totalSum + sales[i];
        }
        return totalSum;
    }

    public double averageSalesMonth(long[] sales) {
        double totalSum = 0;

        for (int i = 0; i < sales.length; i++) {
            totalSum = totalSum + sales[i];
        }
        return totalSum / sales.length;
    }

    public int findMaxSalesMonth(long[] sales) {
        int maxSalesMonth = 0; // проверила

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[maxSalesMonth]) {
                maxSalesMonth = i;
            }
        }
        return maxSalesMonth + 1;// месяца нумеруются с 1, а индексы массива с 0, нужно сдвинуть ответ на 1
    }

    public int findMinSalesMonth(long[] sales) {
        int minSaleMonth = 0; // проверила

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] < sales[minSaleMonth]) {
                minSaleMonth = i;
            }
        }
        return minSaleMonth + 1;
    }

    public int findLastMonthAboveAverage(long[] sales) {
        double average = averageSalesMonth(sales);
        int count = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] < average) {
                count++;
            }
        }
        return count;
    }

    public int findLastMonthBelowAverage(long[] sales) {
        double average = averageSalesMonth(sales);
        int count = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] > average) {
                count++;
            }
        }
        return count;
    }
}


