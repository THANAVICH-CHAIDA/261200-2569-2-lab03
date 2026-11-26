public class Shield {
    private double baseDefense; // s
    private int level;

    public Shield(double baseDefense, int level) {
        this.baseDefense = Math.max(0, baseDefense);
        this.level = Math.max(1, level);
    }

    // Copy constructor ป้องกัน Aliasing ซึ่งคือ ตัวแปร 2 ตัวชี้ไปที่ Object ก้อนเดียวกัน
    // เช่น Sword s2 = s1; จะไม่ได้สร้างดาบเล่มใหม่ แต่เป็นการเอาป้ายชื่อ s2 ไปแปะบนดาบเล่มเดียวกับ s1 ถ้าแก้ค่าผ่าน s2 ค่าของ s1 ก็จะเปลี่ยนตามไปด้วย
    public Shield(Shield other) {
        this.baseDefense = other.baseDefense;
        this.level = other.level;
    }

    public void levelUp() {
        this.level++;
    }

    public int getLevel() {
        return level;
    }

    // สูตร: s * (1 + 0.05 * level)
    public double getDefense() { //หาค่าป้องกันจากโล่โดยอิงตาม lv
        return baseDefense * (1 + 0.05 * level);
    }

    // สูตรตัวคูณความเร็วที่ลดลง: (0.1 + 0.08 * level)
    public double getSpeedDecreaseFactor() { //หาว่าความเร็วลดลงเท่าไหร่จากโล่เพื่อไปคำนวณต่อ
        return 0.1 + 0.08 * level;
    }
}