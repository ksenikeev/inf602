package ru.itis.inf602.lab1_12.linkedlist;

// Описание поведения класса
public interface ILinkedList {
    // Node first;

    int size();
    void add(int value);
    void add(int value, int position); // throw
    void delete(int position); // throw
    int get(int position);  // throw
}
