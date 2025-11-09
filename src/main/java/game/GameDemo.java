package game;

import game.entities.*;
import game.visitors.*;

import java.util.*;

public class GameDemo {
    public static void main(String[] args) {
        List<GameEntity> entities = List.of(
                new Player("Hero", 100, 25),
                new Enemy("Goblin", 60),
                new NPC("Villager")
        );

        System.out.println("=== Before Visitors ===");
        entities.forEach(System.out::println);

        System.out.println("\n=== Applying Damage Visitor ===");
        applyVisitor(entities, new DamageVisitor(20));

        System.out.println("\n=== Applying Heal Visitor ===");
        applyVisitor(entities, new HealVisitor(15));

        System.out.println("\n=== Applying Buff Visitor ===");
        applyVisitor(entities, new BuffVisitor());

        System.out.println("\n=== After Visitors ===");
        entities.forEach(System.out::println);
    }

    private static void applyVisitor(List<GameEntity> entities, EntityVisitor visitor) {
        for (GameEntity entity : entities) {
            entity.accept(visitor);
        }
    }
}
