package it.polito.po.generics;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class Stack<E> implements Iterable<E>{ //Type paramiter E: element, il tipo rappresenta gli elementi all'interno di un contenitore (Array in questo caso). T: tipo per utilizzi generici del tipo
 
    private Object [] elementi;
    private int top =-1;

    public Stack(){
        elementi = new Object[10];
    }

    public Stack(int size){
        elementi = new Object[size];
    }

    public void push(E o){
        if(top==elementi.length-1){
            elementi = Arrays.copyOf(elementi, elementi.length*2); // clono e raddoppio la grandezza del vecchio vettore in uno nuovo
        }
        elementi[++top] = o;
    }
    
    public E pop(){
        if(top==-1){
            throw new NoSuchElementException();
        }
        return (E) elementi[top--];
    }

    public boolean isEmpty(){
        return top == -1;
    }

    public int size(){
        return top + 1;
    }

    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>(){

            private int pos = top;

            @Override
            public boolean hasNext() {
                return pos!=-1;
            }

            @Override
            public E next() {
                if(pos == -1){
                    throw new NoSuchElementException();
                }
                return (E) elementi[pos--];
            }

        };
    }
}
