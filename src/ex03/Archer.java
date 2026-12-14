package ex03;

public class Archer extends GameCharacter {

    public Archer(String name, int health) {
        super(name, health);
    }

    @Override
    public void attack() {
        System.out.println("Archer " + getName() + " looses an arrow");
    }
}