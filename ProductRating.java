package Practical9;

public class ProductRating {
    public static void main(String[] args) {
        int[][] ratings = {
            {4, 5, 4},
            {3, 5, 3},
            {4, 5, 3},
            {1, 2, 1}
        };

        double[] criterionAvg = new double[3];
        double[] customerAvg = new double[ratings.length];

        // Calculate criterion averages
        for (int col = 0; col < 3; col++) {
            int sum = 0;
            for (int row = 0; row < ratings.length; row++) {
                sum += ratings[row][col];
            }
            criterionAvg[col] = (double) sum / ratings.length;
        }

        // Calculate customer averages
        for (int row = 0; row < ratings.length; row++) {
            int sum = 0;
            for (int col = 0; col < 3; col++) {
                sum += ratings[row][col];
            }
            customerAvg[row] = (double) sum / 3;
        }

        System.out.printf("Rating\tProduct\tPackaging\tDelivery\n");
        System.out.printf("Average\t%.2f\t%.2f\t\t%.2f\n", criterionAvg[0], criterionAvg[1], criterionAvg[2]);

        for (int i = 0; i < customerAvg.length; i++) {
            System.out.printf("Customer %d provide the average rating\t%.2f\n", i + 1, customerAvg[i]);
        }
    }
}