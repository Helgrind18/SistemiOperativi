package PuntoDiSella;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ThreadColonna extends Thread{
    private int indice;
    private ArrayList<Integer> colonna = new ArrayList<>();

    public ThreadColonna(ArrayList<Integer> colonna) {
        this.colonna.addAll(colonna);
    }

    @Override
    public void run() {
        //trova il minimo
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < colonna.size(); i++) {
            if(colonna.get(i) < min){
                min = colonna.get(i);
                indice = i;
            }
        }


    }

    public int getIndice() throws InterruptedException {
        this.join();
        return indice;
    }

    public ArrayList<Integer> getColonna() throws InterruptedException {
        this.join();
        return colonna;
    }
}
