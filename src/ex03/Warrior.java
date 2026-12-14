package ex03;

public class Warrior extends GameCharacter {

    public Warrior(String name, int health) {
        super(name, health);
    }

    @Override
    public void attack() {
        System.out.println("Warrior " + getName() + " swings a sword");
    }
}