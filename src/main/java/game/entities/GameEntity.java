package game.entities;

import game.visitors.EntityVisitor;

public interface GameEntity {
    void accept(EntityVisitor visitor);
}
