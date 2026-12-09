package org.example.practice;

public class RotateArrrByKsSteps {


    static int[] rotateArr(int[] arr,int k){

        int effectiveRotatingSteps=k%arr.length;

        int[] ansArr=new int[arr.length];

        int j =0;
        for(int i=arr.length-k;i<arr.length;i++){
            ansArr[j]=arr[i];
            j++;
        }

        for(int i=0;i<arr.length-k;i++){
            ansArr[j]=arr[j];
            j++;
        }

        return ansArr;
    }

    static int[] rotateArrInplace(int[] arr,int k){ // hint reverse both part and then reverse whole
        int effectiveRotatingSteps=k%arr.length;

        int i=0;
        int j=arr.length-effectiveRotatingSteps;
        while(i<j){
            int t=arr[i];
            arr[i]=arr[j];
            arr[j]=t;
            i++;
            j--;
        }
         i=arr.length-effectiveRotatingSteps;
        j=arr.length-effectiveRotatingSteps-1;

        while(i<j){
            int t=arr[i];
            arr[i]=arr[j];
            arr[j]=t;
            i++;
            j--;
        }


        i=0;
        j=arr.length-1;
        while(i<j){
            int t=arr[i];
            arr[i]=arr[j];
            arr[j]=t;
            i++;
            j--;
        }







return arr;


    }
}
