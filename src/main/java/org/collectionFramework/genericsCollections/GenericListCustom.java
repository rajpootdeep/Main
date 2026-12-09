package org.collectionFramework.genericsCollections;

import java.util.Iterator;

public class GenericListCustom<T>  implements Iterable<T>{

    private T array[];
    private int size;

    public GenericListCustom(){
        array = (T[]) new Object[10];
        size = 0;
    }

    public GenericListCustom(int size){
        array = (T[]) new Object[size];
        this.size = size;
    }

    public void add(T item){
        array[size++] = item;
    }
    public T get(int index){
        return array[index];
    }

    @Override
    public Iterator<T> iterator() {

        return new GenericListIterator();


            /*return new Iterator<T>() {
                private int currentIndex = 0;

                @Override
                public boolean hasNext() {
                    return currentIndex < size;
                }

                @Override
                public T next() {
                    return array[currentIndex++];
                }
            };*/
    }

    private class GenericListIterator implements Iterator<T>{
        private int currentIndex = 0;



        @Override
        public boolean hasNext() {
            return currentIndex < size;
        }

        @Override
        public T next() {
            return array[currentIndex++];
        }
    }

}
