package org.collectionFramework.Queue;

import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;

public class PQueueMain {

    public static void main(String[] args) {
        List<Integer> integers = List.of(5, 2, 3, 4, 4, 1);
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>(integers);
       /* Iterator<Integer> iterator = priorityQueue.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }*/

//        while (!priorityQueue.isEmpty()) {
//            Integer integer = priorityQueue.poll();
//            System.out.println(integer);
//        }

        List<StudentMarks> studentMarks = List.of(new StudentMarks(), new StudentMarks(), new StudentMarks());
        PriorityQueue<StudentMarks> studentMarksPriorityQueue = new PriorityQueue<>(studentMarks);
        PriorityQueue<StudentMarks> studentMarksPriorityQueuePriority = new PriorityQueue<>((a,b) -> a.getMathMarks()-b.getMathMarks());
        while (!studentMarksPriorityQueue.isEmpty()) {
            StudentMarks studentMarkss = studentMarksPriorityQueue.poll();
            System.out.println(studentMarkss);
        }


    }
}
