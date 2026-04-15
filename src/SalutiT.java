
public class SalutiT extends Thread{
    private String nome;
    public SalutiT(String nome){

        super(nome);
        this.nome = nome;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Ciao da "+this.getName());
        }
    }

    public static void main(String[] args) {
        SalutiT t = new SalutiT("Thread0");
        t.start();
    }
}
