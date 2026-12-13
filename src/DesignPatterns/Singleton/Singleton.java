package DesignPatterns.Singleton;

public class Singleton {
    // The volatile keyword is mandatory here for Double-Checked Locking:
    // 1. Visibility: Ensures changes made by one thread are immediately seen by all other threads.
    // 2. Ordering: Prevents the CPU/JVM from reordering instructions (which could let a thread
    //    return a half-initialized, crashing object).
    private static volatile Singleton instance;
    private Singleton(){
        System.out.println("Hey!! This is the same object as before");
    }
    //Using SYNCHRONIZED Will allow only 1 thread to run at the time And other Threads which are created will be in a line.
//    public static synchronized Singleton getInstance(){
//        if (instance == null){
//            instance = new Singleton();
//        }
//        return instance;
//    }

    // Double Checked Locking (DCL)
    //Here is your exact explanation polished up into a crisp statement:
    //
    //Two threads arrive: Thread 1 and Thread 2 both see instance == null in the first check and try to create the object (Goes inside the if statement).
    //
    //The Lock Gate: Only Thread 1 is allowed inside the synchronized block first. Thread 2 is made to wait outside.
    //
    //Thread 1 Creates It: Thread 1 passes the second check (null), creates the instance, assigns it, and leaves.
    //
    //Thread 2 Enters: Thread 2 now enters the synchronized block and performs the second check (localInstance == null).
    //
    //Thread 2 Skips Creation: Seeing that the instance is no longer null (thanks to Thread 1), Thread 2 skips object creation entirely and just returns the instance Thread 1 made.
    //
    //Future Threads (Fast Track): Any future threads arriving later will see instance != null at the very first check and skip the lock entirely, avoiding any waiting time! 🚀
    public static Singleton getInstance(){
        Singleton localInstance = instance;
        if (localInstance == null){
            synchronized (Singleton.class){
                if (localInstance == null){
                    localInstance = new Singleton();
                    instance = localInstance;
                }
            }
        }
        return instance;
    }

    public static void main(String[] args) {
//        This may not create a way to thread safety Because multiple threads may create multiple instances simultaneously.
//        so that Multiple objects can be created.
//        As you can see when you run the below programme. without synchonized
//        Singleton st = getInstance();
//        Singleton st1 = getInstance();
//        System.out.println(st == st1);

        //Below Program mentioned in comment
        Runnable task = () -> {
            Singleton st = getInstance();
            System.out.println(Thread.currentThread().getName() + "->" + instance.hashCode());
        };

        Thread t1 = new Thread(task, "Thread 1");
        Thread t2 = new Thread(task, "Thread 2");
        t1.start();
        t2.start();
    }
}
