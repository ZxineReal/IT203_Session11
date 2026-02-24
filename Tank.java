package thuchanh;

public class Tank extends GameCharacter implements ISkill {
    private int shield = 0;

    public Tank(String name, int hp, int attackPower) {
        super(name, hp, attackPower);
    }

    public void attack(GameCharacter target) {
        System.out.println("[Tank] " + this.getName() + " đập mạnh!");
        target.takeDamage(this.getAttackPower());
    }

    public void useUltimate(GameCharacter target) {
        this.shield += 50;
        System.out.println("[Tank] " + this.getName() + " kích hoạt Khiên Bất Diệt (+50 shield)!");
    }

    public void takeDamage(int amount) {
        if (this.shield > 0) {
            int absorbed = Math.min(this.shield, amount);
            this.shield -= absorbed;
            amount -= absorbed;
        }

        super.takeDamage(amount);
    }
}