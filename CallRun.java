// Qns - If you call the run method explicitly then what happened?
//Ans- Nothing will be happened it execute normally, no new Thread is going to be executed.  Only Main Thread  wil be executed ,that always executes

class Thread1 extends Thread {
    Thread1(String s) {
        super(s);
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName());

            try {
                Thread.sleep(1000);
            } catch (Exception e) {

            }
        }
        System.out.println("Thread 1 class run completed");

    }
}

class Thread2 extends Thread {
    Thread2(String s) {
        super(s);
        // start();
    }

    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println(Thread.currentThread().getName());
            // System.out.println("hay");
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
            }
        }

        System.out.println("Thread2 class run  complete");
    }
}

class Thread3 extends Thread {
    Thread3(String s) {
        super(s);
        // start();
    }

    public void run() {
        for (int i = 1; i <= 15; i++) {
            System.out.println(Thread.currentThread().getName());
            // System.out.println("bye");
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
            }
        }
        System.out.println("Thread3 class run  completed");

    }
}

class CallRun {
    public static void main(String[] args) {
        Thread1 t1 = new Thread1("Thread1");
        Thread2 t2 = new Thread2("Thread2");
        Thread3 t3 = new Thread3("Thread3");
        t1.run();
        t2.run();
        t3.run();
        for (int i = 1; i <= 10; i++) {
            System.out.println(Thread.currentThread().getName());
            try {
                Thread.sleep(1000);
            } catch (Exception e) {

            }
        }
        System.out.println(Thread.currentThread().getName() + " MainThread Dead");

    }
}