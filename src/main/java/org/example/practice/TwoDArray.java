package org.example.practice;

import java.util.Scanner;

public class TwoDArray {

    private static int[][] matrixSum(int[][] arr1, int[][] arr2) {
        int[][] result = new int[arr1.length][arr2[0].length];
        for (int r = 0; r < arr1.length; r++) {
            for (int c = 0; c < arr1[r].length; c++) {
                result[r][c] = arr1[r][c] + arr2[r][c];
            }
        }
        return result;
    }

    private static int[][] matrixMultiply(int[][] arr1, int[][] arr2) {  // revise required
        if (arr1[0].length != arr2.length) {
            System.out.println("Column of first array and Row of second array are not equal : " + arr1[0].length + " * " + arr2.length);
            return null;
        }

        int[][] result = new int[arr1.length][arr2[0].length];

        for (int r1 = 0; r1 < arr1.length; r1++) {
            for (int c2 = 0; c2 < arr2[0].length; c2++) {
                int sum = 0;
                for (int t = 0; t < arr2.length; t++) {
                    sum = sum + arr1[r1][t] * arr2[t][c2];
                }
                result[r1][c2] = sum;
            }
        }

        return result;
    }

    private static void reverseEachRow(int[][] arr) {
        for (int r = 0; r < arr.length; r++) {

            int left = 0;
            int right = arr[r].length - 1;
            while (left < right) {
                int t = arr[r][left];
                arr[r][left] = arr[r][right];
                arr[r][right] = t;
                left++;
                right--;
            }
        }

    }


    private static void transposeInplace(int[][] arr) {



    }

    public static void main(String[] args) throws InterruptedException {
        int[][] arr1 = new int[2][2];
        int[][] arr2 = {{1, 2}, {3, 4}};
        Scanner input = new Scanner(System.in);
        /*for (int r = 0; r < arr1.length; r++) {
            System.out.println("Enter the rows of the array: " + r + " row");
            for (int c = 0; c < arr1[r].length; c++) {
                //System.out.println("Enter the columns of the array: " + c + " column");
                arr1[r][c] = input.nextInt();
            }
        }*/


        /*System.out.println("Calling matrixSum for give 2 by 2 matrix.......");

        Thread.sleep(100000);
        printTwoDArray(matrixSum(arr1, arr2));*/


        /*reverseEachRow(arr2);
        printTwoDArray(arr2);*/
    }

    private static void printTwoDArray(int[][] arr) {
        for (int r = 0; r < arr.length; r++) {
            for (int c = 0; c < arr[r].length; c++) {
                System.out.print(arr[r][c] + " ");
            }
            System.out.println();
        }
    }
}
