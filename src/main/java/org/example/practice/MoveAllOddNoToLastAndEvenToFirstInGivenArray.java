package org.example.practice;

import java.util.Arrays;

public class MoveAllOddNoToLastAndEvenToFirstInGivenArray {
    public static void main(String[] args) {
        int[] arr = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9};
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(arrangeArray(arr)));
    }


    static void swap(int[] arr,int i,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    static int[] arrangeArray(int[] arr){
        int left=0;
        int right=arr.length-1;
        while(left<right){
            if(arr[left]%2==0){
                left++;
            } else if (arr[right]%2 != 0) {
                right--;
            }else{
                swap(arr,left,right);
                left++;
                right--;
            }
        }

        return arr;
    }
}
