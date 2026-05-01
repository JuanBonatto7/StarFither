package ar.edu.unrc.dc.starfighter.model.factories.enemies;

import ar.edu.unrc.dc.starfighter.model.entities.enemies.Enemy;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.EnemyStats;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.preemptiveActions.FighterPreemptiveAction;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.preemptiveActions.PreemptiveAction;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.regularActions.FighterRegularAction;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.regularActions.RegularAction;
import ar.edu.unrc.dc.starfighter.model.factories.Factory;
import ar.edu.unrc.dc.starfighter.model.factories.idGenerators.IdGenerator;

/**
 * Factory for creating Fighter enemy entities.
 * Fighters are medium difficulty enemies with balanced stats.
 */
public class FighterFactory implements Factory<Enemy>{
    private final IdGenerator idGenerator;

    private final int maxHealth = 150;
    private final int armour = 10;
    private final int regeneration = 5;
    private final int vision = 10;

    /**
     * Creates a FighterFactory with the specified ID generator.
     *
     * @param idGenerator the ID generator for enemy creation
     */
    public FighterFactory(IdGenerator idGenerator) {
        this.idGenerator = idGenerator;
    }

    /**
     * Creates a new Fighter enemy with predefined stats and behaviors.
     *
     * @return a new Enemy instance representing a Fighter
     */
    @Override 
    public Enemy create() {
        int id = idGenerator.nextId();

        String name = "Fighter";
        EnemyStats stats = new EnemyStats(maxHealth, armour, regeneration, vision);
        PreemptiveAction preemptiveAction = new FighterPreemptiveAction();
        RegularAction regularAction = new FighterRegularAction();

        return new Enemy(id, name, stats, preemptiveAction, regularAction);
    }

    /**
     * Gets the product name for this factory.
     *
     * @return "Fighter Enemy"
     */
    @Override
    public String getProductName() {
        return "Fighter Enemy";
    }
}
