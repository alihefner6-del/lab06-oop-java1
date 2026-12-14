package ex09;

public class Ex09Demo {
    public static void main(String[] args) {
        Product bread = new FoodProduct("Bread", 1.0);
        Product laptop = new ElectronicProduct("Laptop", 1000.0);
        Product jacket = new ClothingProduct("Jacket", 50.0);

        System.out.println(bread.getName() + ": " + bread.calculateFinalPrice());
        System.out.println(laptop.getName() + ": " + laptop.calculateFinalPrice());
        System.out.println(jacket.getName() + ": " + jacket.calculateFinalPrice());
    }
}