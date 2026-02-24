package thuchanh;

public class Mage extends GameCharacter implements ISkill {
    private int mana;

    public Mage(String name, int hp, int attackPower, int mana) {
        super(name, hp, attackPower);
        this.mana = mana;
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }

    public void attack(GameCharacter target) {
        String var10001 = this.name;
        System.out.println("[Pháp sư] " + var10001 + " tấn công " + target.getName() + "!");
        if (this.mana >= 5) {
            this.mana -= 5;
            target.takeDamage(this.attackPower);
        } else {
            target.takeDamage(this.attackPower / 2);
        }

    }

    public void useUltimate(GameCharacter target) {
        String var10001 = this.name;
        System.out.println("[Pháp sư] " + var10001 + " dùng chiêu cuối lên " + target.getName() + "!");
        if (this.mana >= 50) {
            this.mana -= 50;
            target.takeDamage(this.attackPower * 4);
            System.out.println(this.name + " tốn 50 mana.");
        } else {
            System.out.println(this.name + " không đủ mana");
        }

    }

    public void displayInfo() {
        System.out.println("Tên: " + this.name + " | HP: " + this.hp + " | Mana: " + this.mana);
    }
}
