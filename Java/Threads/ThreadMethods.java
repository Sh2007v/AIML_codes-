
public class ThreadMethods {
    static void pause(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
 
    public static void main(String[] args) throws Exception {
 
        // 1. start()
        System.out.println("1. start()");
        Thread t1 = new Thread(
                () -> System.out.println("   Hello from " + Thread.currentThread().getName()),
                "worker-1");
        t1.start();
        t1.join();
 
        // 2. currentThread()
        System.out.println("2. currentThread()");
        System.out.println("   Running in: " + Thread.currentThread().getName());
 
        // 3. sleep()
        System.out.println("3. sleep()");
        long begin = System.currentTimeMillis();
        Thread.sleep(500);
        long elapsed = System.currentTimeMillis() - begin;
        System.out.println("   Slept for at least 500 ms: " + (elapsed >= 500));
 
        // 4. join()
        System.out.println("4. join()");
        Thread t4 = new Thread(() -> {
            pause(300);
            System.out.println("   Worker finished");
        });
        t4.start();
        System.out.println("   Main waiting...");
        t4.join();
        System.out.println("   Main continues");
 
        // 5. interrupt()
        System.out.println("5. interrupt()");
        Thread t5 = new Thread(() -> {
            try {
                Thread.sleep(5000);
                System.out.println("   Woke up normally");
            } catch (InterruptedException e) {
                System.out.println("   Interrupted! flag = "
                        + Thread.currentThread().isInterrupted());
            }
        });
        t5.start();
        Thread.sleep(200);
        t5.interrupt();
        t5.join();
 
        // 6. isAlive()
        System.out.println("6. isAlive()");
        Thread t6 = new Thread(() -> pause(300));
        System.out.println("   Before start:  " + t6.isAlive());
        t6.start();
        System.out.println("   After start:   " + t6.isAlive());
        t6.join();
        System.out.println("   After finish:  " + t6.isAlive());
 
        // 7. getName() / setName()
        System.out.println("7. getName() / setName()");
        Thread t7 = new Thread(() -> { });
        System.out.println("   Default name: " + t7.getName());
        t7.setName("my-thread");
        System.out.println("   New name:     " + t7.getName());
 
        // 8. getPriority() / setPriority()
        System.out.println("8. getPriority() / setPriority()");
        Thread t8 = new Thread(() -> { });
        System.out.println("   Default priority: " + t8.getPriority());
        t8.setPriority(Thread.MAX_PRIORITY);
        System.out.println("   New priority:     " + t8.getPriority());
 
        // 9. setDaemon() / isDaemon()
        System.out.println("9. setDaemon() / isDaemon()");
        Thread t9 = new Thread(() -> { });
        System.out.println("   Default daemon: " + t9.isDaemon());
        t9.setDaemon(true); // must be called before start()
        System.out.println("   After setDaemon(true): " + t9.isDaemon());
 
        // 10. getState()
        System.out.println("10. getState()");
        Thread t10 = new Thread(() -> pause(300));
        System.out.println("   Before start:    " + t10.getState());
        t10.start();
        Thread.sleep(100);
        System.out.println("   While sleeping:  " + t10.getState());
        t10.join();
        System.out.println("   After finish:    " + t10.getState());
    }
}
 