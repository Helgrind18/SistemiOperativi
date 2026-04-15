public class SalutiThreadConRunnable implements Runnable{
    private String nome;

    public SalutiThreadConRunnable(String nome) {
        this.nome = nome;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Saluti da "+nome);
        }
    }

    public static void main(String[] args) {
        SalutiThreadConRunnable stcr = new SalutiThreadConRunnable("Pippo");
        Thread t = new Thread(stcr);
        t.start();
    }
}
