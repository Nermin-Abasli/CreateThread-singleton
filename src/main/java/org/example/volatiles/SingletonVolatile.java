package org.example.volatiles;

public class SingletonVolatile {
    public static SingletonVolatile instance;

    public SingletonVolatile() {

    }

    public static SingletonVolatile getInstance() {
        if (instance == null) {
            synchronized (SingletonVolatile.class) {
                if (instance == null) {
                    instance = new SingletonVolatile();
                }
            }
        }
        return instance;
    }
    public void showMessage() {
        System.out.println("Bu singleton volitale ile yaradilib");
    }
    }

class MainVolitale{
    public static void main(String[] args){
        Runnable task=()->{
            SingletonVolatile s=SingletonVolatile.getInstance();
            System.out.println(Thread.currentThread().getName() +
                    " -> " + s.hashCode());
        };
        new Thread(task, "T1").start();
        new Thread(task, "T2").start();
        new Thread(task, "T3").start();
    }
    }
