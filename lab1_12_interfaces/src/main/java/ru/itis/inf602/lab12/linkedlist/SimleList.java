package ru.itis.inf602.lab12.linkedlist;

public class SimleList {
    public static void main(String[] args) {
        // 1 , 2, 3, 4 -> list

        Node node1 = new Node(1);

        Node node2 = new Node(2);
        node1.setNext(node2);

        Node node3 = new Node(3);
        node2.setNext(node3);

        Node node4 = new Node(4);
        node3.setNext(node4);

        System.out.println(node1);
        System.out.println(node1.getNext());
        System.out.println(node1.getNext().getNext());
        System.out.println(node1.getNext().getNext().getNext());

        // выводим все значения
        Node current = node1;
        for (int i = 0; i < 4; ++i) {
            System.out.println(current);
            current = current.getNext();
        }
        System.out.println(current);

        // добавляем новый элемент в конец:
        // найти последний, создать новый узел,
        // установить ссылку next в последнем элементе на новый узел
        current = node1;
        while (current.getNext() != null) {
            current = current.getNext();
        }
        Node newNode = new Node(5);
        current.setNext(newNode);

        // снова выводим весь список
        current = node1;
        while (current != null) {
            System.out.println(current);
            current = current.getNext();
        }

    }
}
