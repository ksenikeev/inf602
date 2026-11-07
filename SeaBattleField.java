import java.util.Random;

public class SeaBattleField {
    public Ship[] ships;

    public byte[][] fieldState;

    public void createField() {
        Random random = new Random();
        int i = random.nextInt(10);
        System.out.println("createField " + i);
        /*
            создать 10 кораблей
         */
    }

    public SeaBattleField() {
        fieldState = new byte[10][10];
        createField();
    }

    public void showField() {

    }
}