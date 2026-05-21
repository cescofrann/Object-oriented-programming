package mountainhuts;

import java.util.Arrays;

public class AltitudineRanges {
    private final int minAlt; //in maiuscolo solo le costanti (static + final)
    private final int maxAlt;

    public static final AltitudineRanges DEFAULT = new AltitudineRanges(0, Integer.MAX_VALUE);

    public AltitudineRanges(int minAlt, int maxAlt) {
        this.minAlt = minAlt;
        this.maxAlt = maxAlt;
    }


    public AltitudineRanges(String range) {
        String [] vet = range.split("-");
        Arrays.sort(vet);
        minAlt = Integer.parseInt(vet[0]);
        maxAlt = Integer.parseInt(vet[1]);
    }


    public int getMinAlt() {
        return minAlt;
    }


    public int getMaxAlt() {
        return maxAlt;
    }


    @Override
    public String toString() {
        if(this.maxAlt == Integer.MAX_VALUE) return 0 + "-" + "INF";
        return minAlt + "-" +maxAlt;
    }

    
    
}
