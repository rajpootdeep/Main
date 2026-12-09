package org.example.practice;

public class FirstRepeatingNumberInGivenArray {


    static int firstRepeatingNum(int[] arr){

//traverse from beginning
        for(int i=0;i<arr.length-1;i++){
            for(int j=i+1;j<=arr.length;j++){
                if(arr[i]==arr[j]){
                    return arr[i];
                }
            }
        }

        return  -1;

    }

    static int LastRepeatingNum(int[] arr) {

// traverse from last

        return -1;
    }
}
