package org.example.practice;

public class TargetSumTotalNumbersOfTripletInTheArrWhoseSumEqualTo {

  static  String tripletTargetSum(int[] arr, int targetSum){ // brute force
      String s="";
      for(int i=0;i<arr.length;i++){
          for (int j=i+1;j<arr.length;j++){
              for (int k=j+1;k<arr.length;k++){
                  if(arr[i]+arr[j]+arr[k]==targetSum){
                      s=s +" | "+arr[i]+" , "+arr[j]+" , "+arr[k];
                  }
              }
          }
      }
      return s;
  }

    public static void main(String[] args) {

        int[] arr = {1,2,3,4,5,7,0,2,1};
        int target = 6;
        String s=tripletTargetSum(arr,target);
        System.out.printf(s);
    }
}
