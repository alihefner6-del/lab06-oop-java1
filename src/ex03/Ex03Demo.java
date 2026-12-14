package ex03;

import java.util.ArrayList;
import java.util.List;

public class Ex03Demo {
    public static void main(String[] args) {
        List<GameCharacter> party = new ArrayList<>();
        party.add(new Warrior("Ada", 120));
        party.add(new Mage("Lin", 80));
        party.add(new Archer("Sam", 95));

        for (GameCharacter character : party) {
            character.attack();
        }
    }
}