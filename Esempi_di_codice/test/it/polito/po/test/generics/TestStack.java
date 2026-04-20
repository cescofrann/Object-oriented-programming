package it.polito.po.test.generics;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import java.util.Iterator;
import java.util.NoSuchElementException;

import org.junit.Test;

import it.polito.po.generics.Stack;

public class TestStack {
    
    @Test
    public void testStackString(){
        Stack<String> st = new Stack<String>();
        assertTrue(st.isEmpty());

        st.push("uno");
        st.push("due");
        st.push("tre");

        assertEquals(3, st.size());
        String s = st.pop();
        assertEquals("tre", s);
        st.pop();
        st.pop();
        assertTrue(st.isEmpty());
    }

    @Test
    public void testStackInteger(){
        Stack<Integer> st = new Stack<>();
        assertTrue(st.isEmpty());

        st.push(1);
        st.push(2);
        st.push(3);

        assertEquals(3, st.size());
        Integer i = (Integer) st.pop();
        assertEquals(3, i.intValue());
        st.pop();
        st.pop();
        assertTrue(st.isEmpty());
    }

    @Test
    public void testStackIterator(){
        Stack<String> st = new Stack<String>();
        Iterator<String> it = st.iterator();
        final Iterator<String> FINAL_IT = st.iterator();
        Iterator<String> it_noncambiato = st.iterator();
        assertFalse(it.hasNext());
        
        st.push("uno");
        st.push("due");
        st.push("tre");
        
        it = st.iterator(); // dobbiamo aggiornare l'iterator perché quando lo abbiamo creato abbiamo inizzializzato top a -1 e inserendo elementi nello stack non viene aggiornato
        assertTrue(it.hasNext());


        assertEquals("tre", it.next());
        it.next();
        it.next();

        // Con le lambda expression si ha un errore perché assertThrows si aspetta qualcosa che deve comportarsi (o esser definito) come final e quindi non deve cambiare mai. Noi invece sovrascriviamo it, cambiandone il contenuto non ha un comportamento final
        // assertThrows(NoSuchElementException.class, ()->it.next());
        assertThrows(NoSuchElementException.class, ()->FINAL_IT.next());  //così funziona
        assertThrows(NoSuchElementException.class, ()->it_noncambiato.next());
        assertThrows(NoSuchElementException.class, it::next);

        // it_noncambiato = st.iterator(); va in errore perché asserThrows impone a it_noncambiato di comportarsi da final
    }
}
