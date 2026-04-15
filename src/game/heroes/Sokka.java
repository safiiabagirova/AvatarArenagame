package game.heroes;

public class Sokka extends Hero {

    public Sokka() {
        super("Sokka", "Assassin", "None (boomerang)", 85, 0);
    }

    @Override
    public int calculateDamage() {
        // Убийца наносит очень высокий урон (криты)
        int damage = 30 + getLevel() * 7;
        // 30% шанс крита (двойной урон)
        if (Math.random() < 0.3) {
            damage *= 2;
            System.out.println(getName() + " deals CRITICAL damage!");
        }
        return damage;
    }
}