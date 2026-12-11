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


    private static void transposeInplaceSquareMatrix(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                if (i == j) continue;
                int tmp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = tmp;
            }
        }


    }

    private static void rotateSquareMatrix(int[][] arr) {

        //transpose
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                int tmp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = tmp;
            }
        }

        // reverse  each row

        for (int i = 0; i < arr.length; i++) {
            int right = arr[i].length - 1;
            int left = 0;
            while (left < right) {
                int tmp = arr[i][left];
                arr[i][left] = arr[i][right];
                arr[i][right] = tmp;
                left++;
                right--;
            }
        }


    }


    private static void firstNrowsOfPascalTriangle(int n) {
        int[][] ans = new int[n][];
        for (int i = 0; i < n; i++) {
            // each row of jagged array having i+1 columns.
            ans[i] = new int[i + 1];

            // first and last column of each row is 1 in pascal Triangle.
            ans[i][0] = 1;
            ans[i][i] = 1;

            for (int j = 1; j < ans[i].length - 1; j++) {
                ans[i][j] = ans[i - 1][j - 1] + ans[i - 1][j];
            }


        }

    }


    private static void printArrayInSpiralOrder(int[][] arr) {

        int topRow = 0;
        int bottomRow = arr.length - 1;
        int leftCol = 0;
        int rightCol = arr[0].length - 1;
        while (topRow <= bottomRow && leftCol <= rightCol) {

            //top row -> topRow to rightCol

            for (int i = leftCol; i <= rightCol; i++) {
                System.out.print(arr[topRow][i]);
            }
            topRow++;

            //right column -> topRow to bottomRow
            for (int i = topRow; i <= bottomRow; i++) {
                System.out.print(arr[i][rightCol]);
            }
            rightCol--;

            //bottom row -> rightColumn to leftColumn

            for (int i = rightCol; i >= leftCol; i--) {
                System.out.print(arr[bottomRow][i]);
            }
            bottomRow--;


            //left column -> bottomRow to topRow
            for (int i = bottomRow; i >= topRow; i--) {
                System.out.println(arr[i][leftCol]);
                leftCol++;
            }

        }
    }

    private static int[][] generateSpiralMatrixForNCrossN(int n) {
        int[][] matrix = new int[n][n];
        int currentElelmet = 1;
        while (currentElelmet < n * n) {


        }


        return matrix;
    }


    private static int rectangleSumeForGivenTwoCoordinatesUsingprefixSum(int[][] arr, int l1,int r1, int l2, int r2) {
        // find prefix sum for the matrix by row wise and column wise of already row wise prefix sume matrix.
        int sum = 0;



        return sum;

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
