package org.example.practice;

public class PrefixArraySumOrRunningArraySum {

    private static int[] prefixArrSum(int[] arr) {

        for (int i = 1; i < arr.length; i++) {
            arr[i] = arr[i] + arr[i - 1];
        }
        return arr;
    }

    private static Boolean isEqualSubArray(int[] arr) {
        int total = 0;
        for (int i = 0; i < arr.length - 1; i++) {
            total = total + arr[i];
        }


        int prefSum = 0;
        for (int i = 0; i < arr.length - 1; i++) {
            prefSum = prefSum + arr[i];
            if(prefSum == total-prefSum) return true;

        }

        return false;
    }
}
