package game.entities;

import game.visitors.EntityVisitor;

public class Player implements GameEntity {
    private String name;
    private int health;
    private int attackPower;

    public Player(String name, int health, int attackPower) {
        this.name = name;
        this.health = health;
        this.attackPower = attackPower;
    }

    public String getName() { return name; }
    public int getHealth() { return health; }
    public void setHealth(int health) { this.health = health; }
    public int getAttackPower() { return attackPower; }

    @Override
    public void accept(EntityVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "Player{" + name + ", health=" + health + ", attack=" + attackPower + "}";
    }
}
