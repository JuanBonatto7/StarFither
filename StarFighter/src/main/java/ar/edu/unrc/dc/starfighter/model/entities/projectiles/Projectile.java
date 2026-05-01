package ar.edu.unrc.dc.starfighter.model.entities.projectiles;

import ar.edu.unrc.dc.starfighter.model.entities.Entity;
import ar.edu.unrc.dc.starfighter.model.entities.EntityType;
import ar.edu.unrc.dc.starfighter.model.entities.constantMoveBehaviors.ConstantMoveBehavior;
import ar.edu.unrc.dc.starfighter.model.instructions.MoveInstruction;

/**
 * Represents a projectile entity that moves in a constant pattern and can deal damage.
 * Projectiles can be friendly (from the player) or hostile (from enemies).
 */
public class Projectile extends Entity {
    private final ConstantMoveBehavior moveBehavior;
    private final boolean isFriendly;
    private int damage;

    /**
     * Creates a projectile with specified movement behavior, damage, and friendliness.
     *
     * @param id unique entity identifier
     * @param moveBehavior the constant movement behavior for this projectile
     * @param damage the damage value this projectile deals on impact
     * @param isFriendly true if this projectile is from the player, false if from enemies
     */
    public Projectile(int id, ConstantMoveBehavior moveBehavior, int damage, boolean isFriendly) {
        super(id);
        this.moveBehavior = moveBehavior;
        this.damage = damage;
        this.isFriendly = isFriendly;
    }

    public boolean isFriendly() {
        return isFriendly;
    }

    @Override
    public EntityType getEntityType() {
        return EntityType.PROJECTILE;
    }

    public int getDamage() {
        return damage;
    }

    /**
     * Increases the damage of this projectile by the specified amount.
     *
     * @param amount the amount to increase damage by
     */
    public void increaseDamage(int amount) {
        this.damage += amount;
    }

    /**
     * Decreases the damage of this projectile by the specified amount, not below zero.
     *
     * @param amount the amount to decrease damage by
     */
    public void decreaseDamage(int amount) {
        this.damage = Math.max(0, this.damage - amount);
    }
    
    public MoveInstruction getMoveInstruction() {
        return moveBehavior.getMoveInstruction();
    }

    @Override
    public boolean isDestroyed() {
        return damage <= 0;
    }

}
