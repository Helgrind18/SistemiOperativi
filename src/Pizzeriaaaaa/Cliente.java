package Pizzeriaaaaa;

public class Cliente extends Thread{
    private Pizzeria p;
    public Cliente(Pizzeria pizzeria) {
        p = pizzeria;
    }

    @Override
    public void run() {
        try {
            p.mangiaPizza();
            p.pizzaMangiata();
        }catch (InterruptedException e){}
    }
}
