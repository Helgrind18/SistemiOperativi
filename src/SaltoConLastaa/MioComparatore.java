package SaltoConLastaa;

import java.util.Comparator;

public class MioComparatore implements Comparator<Saltatore> {
    @Override
    public int compare(Saltatore o1, Saltatore o2) {
       if(o1.getAltezza() < o2.getAltezza()){
           return 1;
       }
       if(o2.getAltezza() < o1.getAltezza()){
           return -1;
       }
       return 0;
    }
}
