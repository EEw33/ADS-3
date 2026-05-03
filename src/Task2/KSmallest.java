package Task2;

import java.util.Scanner;

public class KSmallest {
    public static void run() {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        int[] arr = new int[n];

        for(int i=0;i<n;i++) {
            arr[i] = input.nextInt();
        }

        n = input.nextInt();

        arr = new MergeSort().mergeSort(arr);

        System.out.print(arr[n-1]);
    }
}
