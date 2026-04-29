package it.polito.po.performance;

public class Statistics {
    private long min;
    private long max;
    private long avg;


    public Statistics(long min, long max, long avg) {
        this.min = min;
        this.max = max;
        this.avg = avg;
    }


    @Override
    public String toString() {
        return "min=" + min + ", max=" + max + ", avg=" + avg;
    }

    
}
