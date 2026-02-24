package thuchanh;

import java.util.Random;

public class Assassin extends GameCharacter implements ISkill {
    private int critChance;

    public Assassin(String name, int hp, int attackPower, int critChance) {
        super(name, hp, attackPower);
        this.critChance = critChance;
    }

    public void attack(GameCharacter target) {
        Random rd = new Random();
        int damage = this.getAttackPower();
        if (rd.nextInt(100) < this.critChance) {
            damage *= 2;
            System.out.println("[Sát thủ] " + this.getName() + " chí mạng!");
        }

        target.takeDamage(damage);
    }

    public void useUltimate(GameCharacter target) {
        int damage = this.getAttackPower() * 3;
        System.out.println("[Sát thủ] " + this.getName() + " tung Tuyệt Ảnh Sát!");
        target.takeDamage(damage);
    }
}