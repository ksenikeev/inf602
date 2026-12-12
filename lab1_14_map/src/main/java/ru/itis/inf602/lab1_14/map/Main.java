package ru.itis.inf602.lab1_14.map;

public class Main {
    public static void main(String[] args) {
        IMap map = new MapImpl();
        map.put(1,"1");
        map.put(1,"2");
        map.put(3,"3");
        map.put(4,"4");
        map.remove(3);
        for (int i : map.keys()) {
            System.out.println(i);
        }
        for (String s : map.values()) {
            System.out.println(s);
        }

    }
}
