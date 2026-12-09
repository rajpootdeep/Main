package org.example.practice;

public class SquaresTheNonDecreasingNumberInSameSortedArr {


    static void rev(int[] arr) {
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    static int[] squiresAndReverse(int[] arr) {
        int left = 0;
        int right = arr.length - 1;
        int[] ans = new int[arr.length];
        int i = 0;
        while (left <= right) {

            if (Math.abs(arr[left]) < Math.abs(arr[right])) {
                ans[i] = arr[right] * arr[right];
                i++;
                right--;
            } else {
                ans[i] = arr[left] * arr[left];
                i++;
                left++;
            }
        }
        rev(ans);
        return ans;
    }

//    static int[] squares(int[] arr) {
//
//        int left = 0;
//        int right = arr.length - 1;
//
//    }
}
