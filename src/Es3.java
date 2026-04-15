public class Es3 {
    public static void main(String[] args) throws InterruptedException {
        Thread t2 = new MyThread();
        t2.start();
        System.out.println(t2.getState()+" "+Thread.currentThread().getState());
    }
    static class MyThread extends Thread{
        @Override
        public void run() {
            try {
                Thread.sleep(5000);
            }catch (InterruptedException e){}
        }
    }
}
