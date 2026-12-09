package org.example.practice;

import java.util.Arrays;

public class KthLargestAndKthSmallestNumInGivenArray {

    static int kthSmallestNum(int k,int[] arr){
        if(k<0 || k>arr.length){
            return 000;
        }
        return  arr[k-1];
    }

    static int kthLargestNum(int k,int[] arr){


        if(k<0 || k>arr.length){
            return  000;

        }
        return  arr[arr.length-k];
    }


    public static void main(String[] args) {

        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        Arrays.sort(arr);
        int k=11;

        int kthSmallest = kthSmallestNum(k, arr);
        int kthLargest = kthLargestNum(k, arr);

        System.out.printf("Kth smallest num  "+ kthSmallest +" and largest num  "+ kthLargest);
    }
}