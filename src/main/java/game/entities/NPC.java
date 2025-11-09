package game.entities;

import game.visitors.EntityVisitor;

public class NPC implements GameEntity {
    private String name;

    public NPC(String name) {
        this.name = name;
    }

    public String getName() { return name; }

    @Override
    public void accept(EntityVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "NPC{" + name + "}";
    }
}
