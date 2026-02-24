package thuchanh;

import java.io.PrintStream;
import java.util.Random;

public class Archer extends GameCharacter implements ISkill {
    private double critChance;
    private double critMultiplier;
    private Random random = new Random();

    public Archer(String name, int hp, int attackPower, double critChance, double critMultiplier) {
        super(name, hp, attackPower);
        this.critChance = critChance;
        this.critMultiplier = critMultiplier;
    }

    public void attack(GameCharacter target) {
        double roll = this.random.nextDouble();
        int damage = this.getAttackPower();
        if (roll < this.critChance) {
            damage = (int)((double)damage * this.critMultiplier);
            PrintStream var10000 = System.out;
            String var10001 = this.getName();
            var10000.println("[Xạ thủ] " + var10001 + " bắn CHÍ MẠNG vào " + target.getName() + "! Gây " + damage + " sát thương!");
        } else {
            PrintStream var5 = System.out;
            String var6 = this.getName();
            var5.println("[Xạ thủ] " + var6 + " bắn vào " + target.getName() + ". Gây " + damage + " sát thương.");
        }

        target.takeDamage(damage);
    }

    public void useUltimate(GameCharacter target) {
        System.out.println("[Xạ thủ] " + this.getName() + " dùng chiêu cuối: Mưa tên!");

        for(int i = 1; i <= 3; ++i) {
            System.out.println("   -> Phát bắn thứ " + i);
            target.takeDamage(this.getAttackPower());
        }

    }
}
