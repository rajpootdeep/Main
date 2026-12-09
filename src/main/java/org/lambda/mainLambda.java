package org.lambda;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class mainLambda {
    public static  void main(String[] arg){
       /* Predicate<Integer> p= (n) -> n>10;
        Predicate<Integer> p1= (n) -> n<1100;
        final var and = p1.and(p);
        System.out.println(and.test(66));*/

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        Predicate<Integer> divisibleBy2=(n) ->{
           return n%2==0;
        };

        Predicate<Integer> divisibleBy3=n -> n%3==0;
        divisibleBy2.and(divisibleBy3).test(6);

        Predicate<Integer> divisibleBy4= new Predicate<Integer>(){
            @Override
            public boolean test(Integer a){
                return true;
            }
        };
        new Predicate<Integer>(){
            @Override
            public boolean test(Integer a){
                return true;
            }
        }.test(6);

    }
}
