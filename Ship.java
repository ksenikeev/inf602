public class Ship {
    public byte size;

    /**
     * система координат от 0
     */
    public byte xStart;
    public byte yStart;
    public byte xEnd;
    public byte yEnd;

    public byte state;
    public byte[] statePart;

    /*
        создать конструктор с аргументами:
        размер корабля, координаты нос, координаты кормы
        проинициализировать statePart
     */
}