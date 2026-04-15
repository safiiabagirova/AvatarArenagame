package game.heroes;

public class Toph extends Hero {

    public Toph() {
        super("Toph", "Tank", "Earth", 150, 80);
    }

    @Override
    public int calculateDamage() {
        // Танк наносит маленький урон, но много здоровья
        return 15 + getLevel() * 3;
    }
}