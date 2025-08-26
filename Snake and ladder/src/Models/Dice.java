package Models;

import java.util.Random;

public class Dice {
    int sides;

    public Dice(int sides) {
        this.sides = sides;
    }

    public int throwDice(){
        return new Random().nextInt(1,sides+1);
    }
}
