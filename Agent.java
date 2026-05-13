// Class induk semua agent di Guild System
public abstract class Agent {

    protected String name; // bisa diakses subclass
    private int hp;        // encapsulation

    public Agent(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    // getter HP
    public int getHp() {
        return hp;
    }

    // setter HP dengan validasi
    public void setHp(int hp) throws DeadAgentException {

        // Jika HP <= 0, agent dianggap mati
        if (hp <= 0) {
            this.hp = 0;
            throw new DeadAgentException(name + " telah gugur di medan perang!");
        }

        this.hp = hp;
    }

    // abstract method untuk polymorphism
    public abstract void ultimateSkill();

    // method tambahan untuk battle
    public void takeDamage(int damage) throws DeadAgentException {
        System.out.println(name + " terkena damage: " + damage);
        setHp(this.hp - damage);
        System.out.println("HP sekarang: " + this.hp);
    }
}