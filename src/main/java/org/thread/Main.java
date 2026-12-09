package org.thread;

public class Main {
    public static void main(String[] args) throws InterruptedException {

//        created -> new > started(Ready to run)  < - > running > dead
//        sleeping, Blocked for join completion, Blocked for I/O ---> Ready to run state
// [ waiting for notification --on notification-> Blocked for lock aquisition ]

//        yield() -> this method will advise jvm to move thread from running state to ready to run state.

//Thread Schedulers in JVM implementation :   preemptive, Tim sliced/Round Robbin

//      Starvation occurs when a thread is unable to gain access to a required resource




//        Thread thread=new Thread(new Runnable() {
//            @Override
//            public void run() {
//                System.out.println("Rammmmmmm");
//            }
//        });
//
//        thread.start();
//        thread.start();


       /* System.out.println("Main is starting...");
       Thread thread1=new Thread1("Thread1");
       //thread1.setDaemon(true);
       thread1.start();
//        Thread thread2=new Thread(new Thread2());
        Thread thread2=new Thread(() -> {
            for (int i=1;i<5;i++){
                System.out.println(Thread.currentThread() + "  :  "+i);
            }
        });
        thread2.start();
        System.out.println("Main is exiting...");*/


        // Stack
      /*  Stack stack = new Stack(5);
        new Thread(() -> {
            int counter = 0;
            while (++counter < 10)
                System.out.println("Pusshed:  " + stack.push(100));
        }, "pusher").start();

        new Thread(() -> {
            int counter = 0;
            while (++counter < 10)
                System.out.println("Popped :   " + stack.pop());
        }, "Popper").start();
        System.out.println("main end");*/



        /*//JOIN
        Thread thread=new Thread(() -> {
            System.out.println(Thread.currentThread());
        },"Our Thread");
            thread.start();
        thread.join(); // first this tread will complete it's execution
       Join() makes current thread wait for another thread to finish,


       join() is used when one thread wants to wait for another thread to finish.

        System.out.println("main is exiting");*/

/*
* wait()
👉 Puts current thread into WAITING and releases the lock until notified
👉 Must be called on the lock object inside synchronized

                    synchronized (lock) {
                        lock.wait();}
* notify()
👉 Wakes one thread waiting on the same object’s monitor
👉 Must be called inside synchronized on same object

                    synchronized (lock) {
                        lock.notify();}
*
* notifyAll()
👉 Wakes all waiting threads on that object’s monitor
*
* join()
👉 Makes current thread wait until another thread finishes,
   using that thread’s monitor internally (wait() + notifyAll() handled by JVM).
👉 Called on Thread object (no explicit synchronized needed).

                            t1.join();
*
*interrupt()
👉 Sends interrupt signal (sets flag / may break blocking calls)
👉 t1.interrupt() sends the interrupt signal to thread t1 (the target thread object), not the caller thread.

                            t1.interrupt();
*
* isInterrupted()
👉 Checks interrupt flag of a thread (does NOT reset it)

                        t1.isInterrupted();
*
*interrupted()
👉 Checks current thread’s interrupt flag and clears it
👉 Static method (Thread class)

                            Thread.interrupted();
*
👉 sleep() makes the current thread pause (TIMED_WAITING) for a specified time
👉 It does NOT release any lock (monitor) when sleeping, unlike wait() which releases the lock and waits indefinitely until notified.
👉 Static method → always affects current thread
                            Thread.sleep(1000); // 1 second
*
*Object Monitor–based (Thread Coordination)

👉 wait, notify, notifyAll
👉 Used for coordination between threads using an object’s monitor (lock);
    must be called inside synchronized on the same object.
*
*
* Thread-level (Internal Thread Control)

👉 join, interrupt, isInterrupted, interrupted
👉 Used for controlling and querying thread lifecycle/state directly via Thread objects (no explicit synchronized needed).
*
* Note: wait/notify are for coordinating threads around shared resources (object monitors),
    while join/interrupt are for managing thread execution and lifecycle directly.
*
*
👉 Monitor = coordination between threads
👉 Thread methods = control of thread itself
*
*
*
*
*
*
*
*
*
*
* */

    }
}
