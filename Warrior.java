package thuchanh;

import java.io.PrintStream;

public class Warrior extends GameCharacter implements ISkill {
    private int armor;

    public Warrior(String name, int hp, int attackPower, int armor) {
        super(name, hp, attackPower);
        this.armor = armor;
    }

    public int getArmor() {
        return this.armor;
    }

    public void setArmor(int armor) {
        this.armor = armor;
    }

    public void attack(GameCharacter target) {
        PrintStream var10000 = System.out;
        String var10001 = this.getName();
        var10000.println("[Chiến binh] " + var10001 + " tấn công " + target.getName() + "!");
        target.takeDamage(this.getAttackPower());
    }

    public void useUltimate(GameCharacter target) {
        PrintStream var10000 = System.out;
        String var10001 = this.getName();
        var10000.println("[Chiến binh] " + var10001 + " dùng chiêu cuối lên " + target.getName() + "!");
        int damage = this.getAttackPower() * 2;
        target.takeDamage(damage);
        int selfDamage = (int)((double)this.getHp() * 0.1);
        this.setHp(this.getHp() - selfDamage);
        var10000 = System.out;
        var10001 = this.getName();
        var10000.println(var10001 + " tự mất " + selfDamage + " HP do gắng sức.");
    }

    public void takeDamage(int amount) {
        int realDamage = Math.max(amount - this.armor, 0);
        super.takeDamage(realDamage);
    }

    public void displayInfo() {
        System.out.println("Tên: " + this.name + " | HP: " + this.hp + " | Giáp: " + this.armor);
    }
}