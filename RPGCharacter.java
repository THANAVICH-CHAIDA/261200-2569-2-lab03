public class RPGCharacter {
    private String name;
    private int level;
    private double hp;
    private double mana;
    private double baseRunSpeed; // r

    private Sword sword;
    private Shield shield;

    public RPGCharacter(String name, int level, double baseRunSpeed) {
        this.name = name;
        this.level = Math.max(1, level); //ป้องกันไม่ให้เลเวลเป็น 0 หรือติดลบ โดยใช้การเทียบค่า
        this.baseRunSpeed = Math.max(0, baseRunSpeed);
        this.hp = getMaxHp();
        this.mana = getMaxMana();
    }

    // การคำนวณค่าสถานะ
    public double getMaxHp() {
        return 100 + 10 * level;
    }

    public double getMaxMana() {
        return 50 + 2 * level;
    }

    public double getMaxRunSpeed() {//ใช้หา speed เพียวๆตาม lv
        return baseRunSpeed * (0.1 + 0.03 * level);
    }

    public double getRunSpeed() {
        double speed = getMaxRunSpeed(); //หา speed เพียวๆก่อนเเละอิงตาม lv
        if (sword != null) {
            speed -= baseRunSpeed * sword.getSpeedDecreaseFactor(); //เอาเข้าสูตรดาบ
        }
        if (shield != null) {
            speed -= baseRunSpeed * shield.getSpeedDecreaseFactor(); //เอาเข้าสูตรโล่
        }
        return Math.max(0, speed);
    }

    // ใส่/ถอดอาวุธ
    public void equipSword(Sword sword) {
        if (sword == null) {
            this.sword = null;
        } else {
            this.sword = new Sword(sword); // สร้างสำเนาดาบเล่มใหม่ให้ตัวละคร
        }
    }

    public void unequipSword() {
        this.sword = null;
    }

    public void equipShield(Shield shield) {
        if (shield == null) {
            this.shield = null;
        } else {
            this.shield = new Shield(shield); // สร้างสำเนาโล่อันใหม่ให้ตัวละคร
        }
    }

    public void unequipShield() {
        this.shield = null;
    }

    public void upgradeSword() {
        if (this.sword != null) {
            this.sword.levelUp();
        }
    }

    public void upgradeShield() {
        if (this.shield != null) {
            this.shield.levelUp();
        }
    }

    // การอัปเลเวลและการต่อสู้
    public void levelUp() {
        this.level++;
        this.hp = getMaxHp(); //update เลือด
        this.mana = getMaxMana(); //update มานา
    }

    public void attack(RPGCharacter target) {
        if (target == null || target == this) return; //กัน attack null หรือตัวเอง
        double damage;
        if (this.sword != null) {
            damage = this.sword.getDamage();
        } else {
            damage = 0;
        }
        target.takeDamage(damage);
    }

    private void takeDamage(double incomingDamage) { // ใช้คำนวณดาเมจที่ได้รับ
        double defense;
        if (this.shield != null) {
            defense = this.shield.getDefense();
        } else {
            defense = 0;
        }
        double netDamage = Math.max(0, incomingDamage - defense);
        this.hp = Math.max(0, this.hp - netDamage); //กัน hp ติดลบ
    }
    public int getSwordLevel() {//เอาเวลดาบของตัวนั้นๆ
        if (this.sword != null) {
            return this.sword.getLevel();
        }
        return 0;
    }

    public int getShieldLevel() {//เอาเวลโล่ของตัวนั้นๆ
        if (this.shield != null) {
            return this.shield.getLevel();
        }
        return 0;
    }
    // Getter ดึงข้อมูลไปอ่านเพราะดึงตรงๆติด private
    public String getName() { return name; }
    public int getLevel() { return level; }
    public double getHp() { return hp; }
    public double getMana() { return mana; }
}