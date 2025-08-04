package com.mycompany.server;

import java.util.LinkedList;

public class CircularBuffer<E> extends LinkedList<E> {

    private final int maxSize;

    public CircularBuffer(int maxSize) {
        this.maxSize = maxSize;
    }

    @Override
    public boolean add(E e) {
        if (size() >= maxSize) {
            removeFirst();
        }
        return super.add(e);
    }
}
