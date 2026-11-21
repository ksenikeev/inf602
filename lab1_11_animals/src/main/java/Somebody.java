import java.util.Random;

public class Somebody extends Animal {

    @Override
    public void move() {
        Random random = new Random();
        xPos = random.nextInt(999);
        yPos = random.nextInt(999);
    }

    public Somebody(String name, int xPos, int yPos) {
        super(name, xPos, yPos);
    }

}
