public class Ship {
    public byte size;
    /**
     * система координат от 0
     */
    public byte xStart;
    public byte yStart;
    public byte xEnd;
    public byte yEnd;

    /* 0 - целый, 1 - ранен, 2 - подбит */
    public byte state;
    /* 0 - целый, 1 - ранен, 2 - подбит */
    public byte[] statePart;

    /*
        создать конструктор с аргументами:
        размер корабля, координаты нос, координаты кормы
        проинициализировать statePart
     */
    public Ship(byte size, byte xStart, byte yStart, byte xEnd, byte yEnd) {
        this.size = size;
        this.xStart = xStart;
        this.yStart = yStart;
        this.xEnd = xEnd;
        this.yEnd = yEnd;
    }
}