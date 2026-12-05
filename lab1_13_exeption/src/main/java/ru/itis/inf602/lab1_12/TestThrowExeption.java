package ru.itis.inf602.lab1_12;

import ru.itis.inf602.lab1_12.linkedlist.MyList;

// Тестируем выброс исключения, инициированный собой
public class TestThrowExeption {
    static void main(String[] args) {

        int[] a = {0, 1, 2, 3};
        System.out.println(a[4]);
        MyList list = new MyList();

        list.add(0);
        list.add(1);
        list.add(2);
        list.add(3);

        list.add(5, 5);
    }
}
