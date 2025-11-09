package game.visitors;

import game.entities.*;

public class DamageVisitor implements EntityVisitor {
    private int damage;

    public DamageVisitor(int damage) {
        this.damage = damage;
    }

    @Override
    public void visit(Player player) {
        player.setHealth(player.getHealth() - damage);
        System.out.println(player.getName() + " takes " + damage + " damage!");
    }

    @Override
    public void visit(Enemy enemy) {
        enemy.setHealth(enemy.getHealth() - damage);
        System.out.println(enemy.getType() + " takes " + damage + " damage!");
    }

    @Override
    public void visit(NPC npc) {
        System.out.println(npc.getName() + " is not a combatant. No damage.");
    }
}
