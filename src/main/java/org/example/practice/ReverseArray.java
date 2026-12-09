package org.example.practice;

import java.util.Arrays;

public class ReverseArray {

    static void reverseArr(int[] arr){
        int i=0;
        int j=arr.length-1;

        while(i<j){
            arr[i]=arr[j]+arr[i];
            arr[j]=arr[i]-arr[j];
            arr[i]=arr[i]-arr[j];
            i++;j--;
        }

        System.out.println(Arrays.toString(arr));

    }

    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7,8,9,10 };
        System.out.println(Arrays.toString(arr));
        reverseArr(arr);
    }
}
