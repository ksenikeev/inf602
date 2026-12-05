package ru.itis.inf602.lab1_12;

import ru.itis.inf602.lab1_12.linkedlist.Node;



public class TestExeption {
    static void main(String[] args) {
        Node node = new Node(2);
        // node.getNext() -> null
        // хорошо бы проанализировать возможную ошибку
        try {
            int a = 10 / 0;
            System.out.println(node.getNext().getValue());

        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("после запроса следующего значения");
    }
}
