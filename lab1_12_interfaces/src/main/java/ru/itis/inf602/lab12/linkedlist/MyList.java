package ru.itis.inf602.lab12.linkedlist;

public class MyList implements ILinkedList {
    private Node first;
    int size;
    private Node tail;

    @Override
    public int size() {
        return size;
    }

    @Override
    public void add(int value) {
        Node node = new Node(value);
        tail.setNext(node);
        tail = node;
    }

    @Override
    public void add(int value, int position) {

    }

    @Override
    public void delete(int position) {

    }

    @Override
    public int get(int position) {
        return 0;
    }
}
