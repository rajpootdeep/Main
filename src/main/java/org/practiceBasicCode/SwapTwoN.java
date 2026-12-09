package org.practiceBasicCode;



class IntToBinary{
    public static void main(String[] ar){
       int a=18;
        System.out.println(new IntToBinary().convert(a));



    }
    int convert(int a){
        String b="";
        while(a>=0){
            int c=a%2;

            b=b+Integer.toString(c);
            a=a/2;
        }

        return Integer.parseInt(b);
    }
}