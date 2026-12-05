package ru.itis.inf602.lab1_12.linkedlist;

public class MyList implements ILinkedList {
    private Node first;
    int size = 0;
    private Node tail;
/*
    public class Node {
        private int value;
        private Node next;
    }
*/
    @Override
    public int size() {
        return size;
    }

    @Override
    public void add(int value) {
        Node node = new Node(value);
        if (size == 0) {
            first = node;
            tail = node;
        } else {
            tail.setNext(node);
            tail = node;
        }
    }

    /*  0, 1, 2, 3  добавить в позицию 5, считая с 0  */
    @Override
    public void add(int value, int position) {
        if (position > size) {
           throw new RuntimeException("Невозможно добавить элемент в позицию " + position);
        }
    }

    @Override
    public void delete(int position) {

    }

    @Override
    public int get(int position) {
        return 0;
    }
}
