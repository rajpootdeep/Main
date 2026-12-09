package org.collectionFramework.genericsCollections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class GenericMain {
    public static void main(String[] args) {
        GenericListCustom<String> newList = new GenericListCustom<>(2);

        List<Integer> list=new ArrayList<>();

        newList.add("a");
        newList.add("b");
        System.out.println("newList: " + newList.get(2));

        Iterator<String> iterator = newList.iterator();
        while(iterator.hasNext()){
            System.out.println(iterator.next());
        }
    }
}
