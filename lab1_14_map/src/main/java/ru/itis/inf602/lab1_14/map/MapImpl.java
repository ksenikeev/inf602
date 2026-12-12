package ru.itis.inf602.lab1_14.map;

public class MapImpl implements IMap {
    private Node first;
    private int size;


    private void add(IEntry value) {
        if (first == null) {
            first = new Node(value);
        } else {
            Node current = first;
            while (current.getNext() != null) {
                current = current.getNext();
            }
            current.setNext(new Node(value));
        }

        size++;
    }
    private Node findNodeByKey(int key) {
        if (first == null) {
            return null;
        }
        Node current = first;
        while (current != null) {
            if (current.getValue().getKey() == key) {
                return current;
            }
            current = current.getNext();
        }
        return null;
    }

    @Override
    public void put(int key, String value) {
        Node current = findNodeByKey(key);
        if (current == null) {
            // добавляем новый узел
            add(new EntryImpl(key, value));
        } else {
            // изменяем значение в найденном по ключу узле (ключ сохраниться, значение изменится)
            current.setValue(new EntryImpl(key, value));
        }
    }

    @Override
    public String get(int key) throws KeyNotFoundException {
        Node node = findNodeByKey(key);
        if (node != null) {
            return node.getValue().getValue();
        }
        else {
            throw new KeyNotFoundException("Значение по ключу" + key + " не найдено.");
        }
    }

    @Override
    public int[] keys() {
        return null;
    }

    @Override
    public String[] values() {
        return null;
    }

    @Override
    public String remove(int key) {
        return null;
    }

    @Override
    public int size() {
        return 0;
    }
}
