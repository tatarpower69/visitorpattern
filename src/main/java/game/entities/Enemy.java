package game.entities;

import game.visitors.EntityVisitor;

public class Enemy implements GameEntity {
    private String type;
    private int health;

    public Enemy(String type, int health) {
        this.type = type;
        this.health = health;
    }

    public String getType() { return type; }
    public int getHealth() { return health; }
    public void setHealth(int health) { this.health = health; }

    @Override
    public void accept(EntityVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "Enemy{" + type + ", health=" + health + "}";
    }
}
