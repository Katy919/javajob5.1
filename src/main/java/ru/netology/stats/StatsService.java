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

    public int findMaxSalesMonth(int[] sales) {
        int maxSalesMonth = 0; // проверила

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[maxSalesMonth]) {
                maxSalesMonth = i;
            }
        }
        return maxSalesMonth + 1;// месяца нумеруются с 1, а индексы массива с 0, нужно сдвинуть ответ на 1
    }

    public int findMinSalesMonth(int[] sales) {
        int minSaleMonth = 0; // проверила

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] < sales[minSaleMonth]) {
                minSaleMonth = i;
            }
        }
        return minSaleMonth + 1;
    }

    public double averageSalesNonth(int[] sales) {
        double totalSum = 0;
        double average = 0;
        for (int i = 0; i < sales.length; i++) {
            totalSum = totalSum + sales[i];
            average = totalSum / sales.length;

            if (average < 15) {
                average++;
            }
        }
        return average;
    }

    public double averageSalesHonth(int[] sales) {
        double totalSum = 0;
        double average = 0;
        for (int i = 0; i < sales.length; i++) {
            totalSum = totalSum + sales[i];
            average = totalSum / sales.length;

            if (average > 15) {
                average++;
            }
        }
        return average;
    }
}


