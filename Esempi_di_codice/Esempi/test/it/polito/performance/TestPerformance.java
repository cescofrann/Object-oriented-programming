package it.polito.performance;

import org.junit.jupiter.api.Test;

import it.polito.po.performance.Performance;
import it.polito.po.performance.Statistics;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Assertions.*;

public class TestPerformance {

    Runnable algoritmoString = ()->{
        final int N = 100000;
        String s = "";
        for(int i=0; i<N;i++){
            s+=i;
        }
    };
    
    Runnable algoritmoStringBuilder = ()->{
        final int N = 100000;
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<N;i++){
            sb.append(i);
        }
    };
    @Test
    public void testMeasure(){
        // interface Algoritmo{
        //     void esegui();
        // }

        // Un interfaccia già esistente è
        // interface Runnable {
        //     void run();
        // }

        long time = Performance.measure(algoritmoString);

        assertTrue(time > 0);
        assertTrue(time > 4000);//controlliamo che ci metta più di 4 secondi. questo test non è significativo perché dipende dalle condizioni istantane del pc
    }

    @Test
    public void testMeasureAll(){
        Performance p = new Performance();
        p.addAlgorithm("String concat", algoritmoString);
        p.addAlgorithm("String builder", algoritmoStringBuilder);

        Map<String, Long> misure = p.measureAll();
        assertNotNull(misure);
        assertEquals(2, misure.size());
        assertTrue(misure.containsKey("String concat"));
        assertTrue(misure.get("String concat") > misure.get("String builder"));

        IO.println(misure);
    }

        @Test
        public void testCollect(){
            Performance p = new Performance();
            p.addAlgorithm("String concat", algoritmoString);
            p.addAlgorithm("String builder", algoritmoStringBuilder);
    
            Map<String, List<Long>> misure = p.collectMeasures(4);
            assertNotNull(misure);
            assertEquals(2, misure.size());
            assertTrue(misure.containsKey("String concat"));
            assertEquals(4,misure.get("String concat").size());
    
            IO.println(misure);
        }

        @Test
        public void testStatistics(){
            Performance p = new Performance();
            p.addAlgorithm("String concat", algoritmoString);
            p.addAlgorithm("String builder", algoritmoStringBuilder);
    
            Map<String, List<Long>> misure = p.collectMeasures(4);
            Map<String, Statistics> stat = p.statistics();

            assertNotNull(misure);
            assertEquals(2, misure.size());
            assertTrue(misure.containsKey("String concat"));
            assertEquals(4,misure.get("String concat").size());

    
            IO.println(misure);
            IO.println(stat);
        }
    }
