package org.example;
import java.util.Arrays;
import java.util.Scanner;

public class Task3_Median {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);

        int median = arr[n / 2];
        System.out.println(median);
    }
}