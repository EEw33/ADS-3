package Task4;

import java.util.Scanner;

public class ShippingCapacity {

    public static void run() {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        int[] weights = new int[n];

        for (int i = 0; i < n; i++) {
            weights[i] = input.nextInt();
        }

        int days = input.nextInt();

        int result = BinarySearchShipping.findMinimumCapacity(weights, days);

        System.out.println(result);
    }
}