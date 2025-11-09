package game.visitors;

import game.entities.*;

public interface EntityVisitor {
    void visit(Player player);
    void visit(Enemy enemy);
    void visit(NPC npc);
}
