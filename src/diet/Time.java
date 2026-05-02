package diet;

public class Time implements Comparable<Time>{
    private int ora;
    private int min;

    public Time(String orario){
        String o[] = orario.split(":");
        ora = Integer.parseInt(o[0]);
        min = Integer.parseInt(o[1]);
    }


    @Override
    public int compareTo(Time o) {
        if(ora != o.getOra())
            return ora - o.getOra();
        else{
            if(min!= o.getMin())
                return min - o.getMin();
        }
        return 0;
    }

    public int getOra() {
        return ora;
    }

    public int getMin() {
        return min;
    }


    @Override
    public String toString() {
        
        return String.format("%02d:%02d", ora, min);
    }

}
