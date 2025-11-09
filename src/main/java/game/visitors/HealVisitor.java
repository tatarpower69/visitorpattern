package game.visitors;

import game.entities.*;

public class HealVisitor implements EntityVisitor {
    private int healAmount;

    public HealVisitor(int healAmount) {
        this.healAmount = healAmount;
    }

    @Override
    public void visit(Player player) {
        player.setHealth(player.getHealth() + healAmount);
        System.out.println(player.getName() + " heals " + healAmount + " HP!");
    }

    @Override
    public void visit(Enemy enemy) {
        System.out.println(enemy.getType() + " cannot be healed!");
    }

    @Override
    public void visit(NPC npc) {
        System.out.println(npc.getName() + " feels refreshed!");
    }
}
