package Snowboarder;

import java.util.Comparator;

public class Comparatore implements Comparator<Snowboarder> {
    @Override
    public int compare(Snowboarder o1, Snowboarder o2) {
       // System.out.println("Comparo "+o1.getNumeroSnowboarder()+ " "+o2.getNumeroSnowboarder());
        if(o1.getTempo() <= o2.getTempo()){
            return -1;
        }
        /*if(o1.getTempo() == o2.getTempo()){
            return 0;
        }*/
        return 1;
    }
}
