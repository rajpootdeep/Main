package org.example.practice;

import java.util.Arrays;

public class SortArrConsistingOfZoreAndOneUsingTwoPointers {

    /*
    * can have out of bound exception in edge cases
    * so optimised and clean logic is :
    *    while (left < right) {
           if (arr[left] == 0) {
               left++;
           } else if (arr[right] == 1) {
               right--;
           } else {            // arr[left] == 1 && arr[right] == 0
               swap(left, right, arr);
               left++;
               right--;
           }
       }*/
    static int[] sortArr(int[] arr) {// use left and right pointer

        int left = 0, right = arr.length - 1;


        while (left < right) {

            if (arr[left] == 1 && arr[right] == 0) {
                swap(left, right, arr);
                left++;
                right--;
            }
            if (arr[left] == 0) {
                left++;
            }
            if (arr[right] == 1) {
                right--;
            }


        }
        return arr;
    }

    private static void swap(int left, int right, int[] arr) {
        arr[left] = arr[left] + arr[right];
        arr[right] = arr[left] - arr[right];
        arr[left] = arr[left] - arr[right];
    }


    public static void main(String[] args) {
        int[] arr = new int[]{0, 1, 0, 0, 1, 1, 1, 0, 0, 1, 0, 1};

        System.out.println(Arrays.toString(arr));


        System.out.println(Arrays.toString(sortArr(arr)));
    }

}
