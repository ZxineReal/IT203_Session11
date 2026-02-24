package thuchanh;

public abstract class GameCharacter {
    static int count = 0;
    protected String name;
    protected int hp;
    protected int attackPower;

    public GameCharacter(String name, int hp, int attackPower) {
        this.name = name;
        this.hp = hp;
        this.attackPower = attackPower;
        ++count;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHp() {
        return this.hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getAttackPower() {
        return this.attackPower;
    }

    public void setAttackPower(int attackPower) {
        this.attackPower = attackPower;
    }

    public abstract void attack(GameCharacter var1);

public void takeDamage(int amount) {
    this.hp -= amount;
    if (this.hp <= 0) {
        this.hp = 0;
        System.out.println(this.name + " đã bị hạ gục!");
    } else {
        System.out.println(this.name + " mất " + amount + " máu, còn lại " + this.hp + " HP.");
    }

}

void displayInfo() {
    System.out.println("Name: " + this.name + " - Hp: " + this.hp + " - attack power: " + this.attackPower);
}
}
