public class StatoDeiThread {
    public static void main(String[] args) throws InterruptedException {
        MyThread t = new MyThread();
        // Il thread è stato creato (new) ma non ancora avviato (start())
        System.out.printf("Stato di %s: %s\n", t.getName(), t.getState());

        // Il thread è stato avviato (start())
        t.start();
        System.out.printf("Stato di %s: %s\n", t.getName(), t.getState());

        //t.start(); //java.lang.IllegalThreadStateException

        // Attendiamo 3 sec per permettere al thread di eseguire la sua sleep ->
        Thread.sleep(1000);
        System.out.printf("Stato di %s: %s\n", t.getName(), t.getState());

        // Attendiamo 5 sec per permettere al thread di terminare ->
        Thread.sleep(2000);
        System.out.printf("Stato di %s: %s\n", t.getName(), t.getState());


        ThreadA tA = new ThreadA("Thread-A");
        ThreadB tB = new ThreadB("Thread-B", tA);
        // I thread sono stati creati (new) ma non ancora avviati (start())
        System.out.printf("1. Stato di %s: %s\n", tA.getName(), tA.getState());
        System.out.printf("2. Stato di %s: %s\n", tB.getName(), tB.getState());

        tA.start();
    	Thread.sleep(10);
        tB.start();
        // I thread sono stati avviati (start)
        System.out.printf("3. Stato di %s: %s\n", tA.getName(), tA.getState());

        // Il ThreadB deve attendere che il ThreadA finisca in maniera indefinita ->
        System.out.printf("4. Stato di %s: %s\n", tA.getName(), tA.getState());
        System.out.printf("5. Stato di %s: %s\n", tB.getName(), tB.getState());

        // Attendiamo che ThreadA e ThreadB terminino
        System.out.println(Thread.currentThread().getName());
        tA.join();
        tB.join();
        System.out.printf("6. Stato di %s: %s\n", tA.getName(), tA.getState());
        System.out.printf("7. Stato di %s: %s\n", tB.getName(), tB.getState());
    }

    static class ThreadA extends Thread {
        public ThreadA(String name) {
            super(name);
        }

        @Override
        public void run() {
            try {
                System.out.println("Ciao Giuseppe");
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    static class ThreadB extends Thread {
        private ThreadA tA;

        public ThreadB(String name, ThreadA tA) {
            super(name);
            this.tA = tA;
        }

        @Override
        public void run() {
            try {
                tA.join();
                System.out.println("Qui il thread corrente è"+Thread.currentThread().getName());
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    static class MyThread extends Thread {
        @Override
        public void run() {
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}



