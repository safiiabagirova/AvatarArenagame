package game.heroes;

public class Katara extends Hero {

    public Katara() {
        super("Katara", "Mage/Support", "Water", 90, 140);
    }

    @Override
    public int calculateDamage() {
        // Маг/поддержка наносит средний урон
        return 20 + getLevel() * 4;
    }

    // Специальный метод лечения
    public int healAmount() {
        return 30 + getLevel() * 5;
    }
}