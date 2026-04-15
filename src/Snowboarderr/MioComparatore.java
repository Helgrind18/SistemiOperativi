package Snowboarderr;

import java.util.Comparator;

public class MioComparatore implements Comparator<Snowboarder> {

    @Override
    public int compare(Snowboarder o1, Snowboarder o2) {
        if(o1.getTempo() < o2.getTempo()){
            return -1;
        }
        if(o1.getTempo() == o2.getTempo()){
            return 0;
        }
        return 1;
    }
}
