import java.util.Random;

/**
 * Class to describe a basic Battle Duck
 */

public class BattleDuck {
    private String color;
    private final String name;
    private int damage;
    private int hitPoints;

    // constructor

    /**
     * Constructor for a battle duck, default color is yellow
     *
     * @param name Name of the battleduck
     * @param damage Base damage done by battleduck
     * @param hitPoints Hp of the battleduck
     */
    public BattleDuck(String name, int damage, int hitPoints){
        this.name = name;
        this.damage = damage;
        this.hitPoints = hitPoints;
        this.color = "yellow";
    }

    /**
     * Overloaded constructor for a battle duck
     *
     * @param name Name of the battleduck
     * @param damage Base damage done by battleduck
     * @param hitPoints Hp of the battleduck
     * @param color Color of the battleduck
     */
    public BattleDuck(String name, int damage, int hitPoints, String color){
        this.name = name;
        this.damage = damage;
        this.hitPoints = hitPoints;
        this.color = color;
    }

    /**
     * Diagnostic method for checking a battle duck's stats
     */
    // TODO override the toString method with something like this?
    public void sayHi(){
        System.out.printf("Hi, I'm a %s battle duck named %s. I do %d damage and I have %d hp.%n", color, name, damage, hitPoints);
    }

    /**
     * Do damage to the target duck.
     *
     * @param target The battleduck to get damaged.
     */
    public void damageDuck(BattleDuck target){
        Random random = new Random();
        int damageRoll = random.nextInt(1, this.damage+1);
        System.out.printf("%s did %d damage to %s%n", this.name, damageRoll , target.name);
        target.hitPoints -= damageRoll;
    }

    // getter methods
    public String getName() {
        return this.name;
    }

    public int getHitPoints(){
        return this.hitPoints;
    }

    public String getColor() {
        return color;
    }

    // setter methods
    public void setColor(String color){
        this.color = color;
    }
}
