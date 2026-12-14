package ex03;

public class Mage extends GameCharacter {

    public Mage(String name, int health) {
        super(name, health);
    }

    @Override
    public void attack() {
        System.out.println("Mage " + getName() + " casts a firebolt");
    }
}