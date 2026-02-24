package thuchanh;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Random random = new Random();
        System.out.println("=== ARENA OF HEROES ===\n");

        List<GameCharacter> characters = new ArrayList<>();

        Warrior warrior = new Warrior("Garen", 500, 50, 20);
        Mage mage = new Mage("Lux", 300, 40, 200);
        Archer archer = new Archer("Ashe", 280, 35, 0.3, 2.0);
        Assassin assassin = new Assassin("Zed", 250, 60, 40);
        Tank tank = new Tank("Malphite", 700, 30);

        GameCharacter goblin = new GameCharacter("Goblin", 100, 10) {
            @Override
            public void attack(GameCharacter target) {
                System.out.println("[Quái vật] Goblin tấn công!");
                System.out.println("Goblin cắn trộm...");
                target.takeDamage(10);
            }
        };

        characters.add(warrior);
        characters.add(mage);
        characters.add(archer);
        characters.add(assassin);
        characters.add(tank);
        characters.add(goblin);

        System.out.println("=== BẮT ĐẦU ĐẤU TRƯỜNG SINH TỬ ===");
        System.out.println("Số lượng tướng tham gia: " + characters.size());

        int roundCount = 1;
        while (characters.size() > 1) {
            System.out.println("\n---------------------------------");
            System.out.println("VÒNG ĐẤU THỨ " + roundCount);

            int index1 = random.nextInt(characters.size());
            int index2 = random.nextInt(characters.size());
            while (index1 == index2) {
                index2 = random.nextInt(characters.size());
            }

            GameCharacter p1 = characters.get(index1);
            GameCharacter p2 = characters.get(index2);

            int p1StartHp = p1.getHp();
            int p2StartHp = p2.getHp();
            int p1StartMana = (p1 instanceof Mage) ? ((Mage) p1).getMana() : 0;
            int p2StartMana = (p2 instanceof Mage) ? ((Mage) p2).getMana() : 0;

            System.out.println(">>> TRẬN ĐẤU BẮT ĐẦU: " + p1.getName() + " VS " + p2.getName());

            while (true) {
                performAction(p1, p2);
                Thread.sleep(1000);
                if (checkDeath(p2, characters)) {
                    p1.setHp(p1StartHp);
                    if (p1 instanceof Mage) {
                        ((Mage) p1).setMana(p1StartMana);
                    }
                    System.out.println(">>> " + p1.getName() + " thắng và được hồi phục về trạng thái ban đầu!");
                    break;
                }

                Thread.sleep(1000);

                performAction(p2, p1);
                Thread.sleep(1000);
                if (checkDeath(p1, characters)) {
                    p2.setHp(p2StartHp);
                    if (p2 instanceof Mage) {
                        ((Mage) p2).setMana(p2StartMana);
                    }
                    System.out.println(">>> " + p2.getName() + " thắng và được hồi phục về trạng thái ban đầu!");
                    break;
                }
                System.out.println();
            }
            roundCount++;
        }

        System.out.println("\n=================================");
        System.out.println("NHÀ VÔ ĐỊCH LÀ: " + characters.get(0).getName().toUpperCase());
        System.out.println("=================================");
    }

    public static void performAction(GameCharacter attacker, GameCharacter defender) {
        Random rand = new Random();
        boolean useUlt = rand.nextDouble() < 0.2;

        if (useUlt && attacker instanceof ISkill) {
            ((ISkill) attacker).useUltimate(defender);
        } else {
            attacker.attack(defender);
        }
    }

    public static boolean checkDeath(GameCharacter victim, List<GameCharacter> list) {
        if (victim.getHp() <= 0) {
            System.out.println(">>> " + victim.getName() + " ĐÃ BỊ LOẠI KHỎI CUỘC CHƠI!");
            list.remove(victim);
            return true;
        }
        return false;
    }
}
