public class Main {
    public static void main(String[] args) {
        RPGCharacter hero = new RPGCharacter("Draft", 10, 100.0); //สร้างตัว
        RPGCharacter enemy = new RPGCharacter("Max", 4, 100.0);
        System.out.println("-------------------Base Speed and Name-------------------------");
        System.out.println(hero.getName()+ " (Hero) Max Run Speed at level "+ hero.getLevel() + ": " + hero.getRunSpeed()); // speed เริ่มต้น
        System.out.println(enemy.getName()+ " (Enemy) Max Run Speed at level "+ enemy.getLevel()+": " + enemy.getRunSpeed());
        System.out.println("-------------------Speed after equip---------------------------");
//---------------------------------------------------------------------------------------------------//
        Sword sword1 = new Sword(30.0, 1); //สร้างดาบ
        Shield shield1 = new Shield(10.0, 1); //สร้างโล่

        hero.equipSword(sword1); //ใส่ดาบ
        enemy.equipShield(shield1); //ใส่โล่
        hero.equipShield(shield1);
//---------------------------------------------------------------------------------------------------//
        System.out.println("Hero Run Speed after equipSword: " + hero.getRunSpeed()); //ความเร็ว hero
        System.out.println("Enemy Run Speed after equipShield: " + enemy.getRunSpeed()); //ความเร็ว enemy
//---------------------------------------------------------------------------------------------------//
        System.out.println("-------------------first Hp and second Hp----------------------");
        System.out.println("Enemy HP before attack: " + enemy.getHp()); //Hp enemy
        hero.attack(enemy); //22.5 Damage
        System.out.println("Enemy HP after attack: " + enemy.getHp()); //Hp enemy after attack
        System.out.println("--------------------Hero lv up and Base Hp---------------------");
//---------------------------------------------------------------------------------------------------//
        // ทดสอบอัปเลเวลตัวละครและดาบเเละการโดนตีอีกรอบ
        System.out.println("Hero Hp: " + hero.getHp());
        System.out.println("Hero Mana: " + hero.getMana());
        hero.levelUp(); //เเก้ค่า hp mana auto
        System.out.println("*-hero level up!!!-*");
        System.out.println("Hero level: " + hero.getLevel());
        System.out.println("Hero Hp: " + hero.getHp());
        System.out.println("Hero Mana: " + hero.getMana());
        System.out.println("--------------------Upgrade sword shield-----------------------");
        hero.upgradeSword();
        System.out.println("*-upgrade hero sword-*");
        enemy.upgradeShield();
        System.out.println("*-upgrade enemy shield-*");

        System.out.println("Sword1 level: " + sword1.getLevel() + " because this is base sword1"); //ได้ตัว base เสมอ
        System.out.println("Hero Sword level: " + hero.getSwordLevel());

        System.out.println("Enemy Shield level: " + enemy.getShieldLevel());
        System.out.println("Hero Shield level: " + hero.getShieldLevel());
        hero.attack(enemy); //25 Damage
        System.out.println("Enemy HP after 2nd attack: " + enemy.getHp());
    }
}