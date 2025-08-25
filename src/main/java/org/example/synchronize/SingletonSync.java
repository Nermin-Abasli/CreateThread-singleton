package org.example.synchronize;

public class SingletonSync {
    private static SingletonSync instance;

    public SingletonSync() {}

    public static synchronized SingletonSync getInstance(){
        if (instance==null){
            instance=new SingletonSync();
        }
        return instance;
    }
    public void showMessseage(){
        System.out.println("Bu singleton synchorinized ile yaradilib");
    }
    }
 class MainSync {
    public static void main(String[] args) {
        Runnable task = () -> {
            SingletonSync s = SingletonSync.getInstance();
            System.out.println(Thread.currentThread().getName() +
                    " -> " + s.hashCode());
        };

        new Thread(task, "T1").start();
        new Thread(task, "T2").start();
        new Thread(task, "T3").start();
}
}
