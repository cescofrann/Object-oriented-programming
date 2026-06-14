package it.polito.po.esempi;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;

public class DateTime {
    public static void main(String[] args) {
        LocalDate adesso = LocalDate.now();
        LocalDateTime adessoTime = LocalDateTime.now();
        IO.println(adesso);
        IO.println(adessoTime);

        // LocalDate domani = adesso.plus(1, ChronoUnit.DAYS);
        LocalDate domani = adesso.plusDays(1);
        
        IO.println(domani);

        LocalDateTime domaniTime = adessoTime.plusYears(1);
        IO.println(domaniTime);

        LocalDate prossimoPrimoDelMese = LocalDate.now().with(TemporalAdjusters.firstDayOfNextMonth());


        Instant inizio = Instant.now();
        for(int i=0; i<10000000 ;i++){
            double k = Integer.valueOf(i).intValue()*Math.random();
        }
        Instant fine = Instant.now();

        Duration intervallo = Duration.between(inizio, fine);
        IO.println(intervallo);
    }
}
