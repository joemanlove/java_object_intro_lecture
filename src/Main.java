public class Main {
    public static void main(String[] args) {
        System.out.println("Objects!");

        BattleDuck yanni = new BattleDuck("Yanni", 4, 15);
        yanni.sayHi();

        BattleDuck patrick = new BattleDuck("Patrick", 5, 12, "pink");
        patrick.sayHi();

        System.out.println(yanni.getColor());
        yanni.setColor("red");
        yanni.sayHi();

        patrick.damageDuck(yanni);
        yanni.sayHi();
    }
}