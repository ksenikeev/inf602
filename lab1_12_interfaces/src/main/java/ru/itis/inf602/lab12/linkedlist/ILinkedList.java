package ru.itis.inf602.lab12.linkedlist;

// Описание поведения класса
public interface ILinkedList {
    // Node first;

    int size();
    void add(int value);
    void add(int value, int position);
    void delete(int position);
    int get(int position);
}
