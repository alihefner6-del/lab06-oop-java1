package ex03;

public abstract class GameCharacter {
    private final String name;
    private final int health;

    public GameCharacter(String name, int health) {
        this.name = name;
        this.health = Math.max(0, health);
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public abstract void attack();
}