class StampanteT extends Thread{
    private int da, a;
    public StampanteT(int da, int a){
        this.da = da;
        this.a = a;
    }

    @Override
    public void run() {
        Thread t = Thread.currentThread();
        System.out.println(t.getId()+" "+t.getName());
        for (int i = da; i < a; i++) {
            System.out.println(i+" ");
        }
        System.out.println("A capo");
    }
}
public class CurrentThreadName {
    public static void main(String[] args) {
        StampanteT st = new StampanteT(1,10);
        st.start();
        Thread t = Thread.currentThread();
        System.out.println("Riga 23 = "+t.getId()+" "+t.getName());
    }
}
