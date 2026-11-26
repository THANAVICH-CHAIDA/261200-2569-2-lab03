public class Sword {
    private double baseDamage; // d
    private int level;

    public Sword(double baseDamage, int level) {
        this.baseDamage = Math.max(0, baseDamage);
        this.level = Math.max(1, level);
    }

    // Copy constructor ป้องกัน Aliasing ซึ่งคือ ตัวแปร 2 ตัวชี้ไปที่ Object ก้อนเดียวกัน
    // เช่น Sword s2 = s1; จะไม่ได้สร้างดาบเล่มใหม่ แต่เป็นการเอาป้ายชื่อ s2 ไปแปะบนดาบเล่มเดียวกับ s1 ถ้าแก้ค่าผ่าน s2 ค่าของ s1 ก็จะเปลี่ยนตามไปด้วย
    public Sword(Sword other) {
        this.baseDamage = other.baseDamage;
        this.level = other.level;
    }

    public void levelUp() {
        this.level++;
    }

    public int getLevel() {
        return level;
    }

    // จากสูตร d * (1 + 0.1 * level)
    public double getDamage() { //หาดาเมจจากดาบโดยอิงตาม lv
        return baseDamage * (1 + 0.1 * level);
    }

    // สูตรตัวคูณความเร็วที่ลดลง (0.1 + 0.04 * level)
    public double getSpeedDecreaseFactor() { //หาว่าความเร็วลดลงเท่าไหร่จากดาบเพื่อไปคำนวณต่อ
        return 0.1 + 0.04 * level;
    }
}