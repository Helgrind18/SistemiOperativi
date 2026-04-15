import java.util.Random;
import java.util.concurrent.Semaphore;

public class MainCuscinetto {
    private static final int minAttesa = 50;
    private static final int maxAttesa = 100;
    private static Random random = new Random();
    public static void main(String[] args) {
        System.out.println(random.nextInt((maxAttesa-minAttesa)+minAttesa)+1);
    }
}
