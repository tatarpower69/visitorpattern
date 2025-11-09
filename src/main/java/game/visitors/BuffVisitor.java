package game.visitors;

import game.entities.*;

public class BuffVisitor implements EntityVisitor {
    @Override
    public void visit(Player player) {
        System.out.println(player.getName() + " gains +5 attack power!");
    }

    @Override
    public void visit(Enemy enemy) {
        System.out.println(enemy.getType() + " grows stronger!");
    }

    @Override
    public void visit(NPC npc) {
        System.out.println(npc.getName() + " receives a friendly buff!");
    }
}
