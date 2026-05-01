package ar.edu.unrc.dc.starfighter.model.factories.enemies;

import ar.edu.unrc.dc.starfighter.model.entities.enemies.Enemy;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.EnemyStats;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.preemptiveActions.GruntPreemptiveAction;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.preemptiveActions.PreemptiveAction;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.regularActions.GruntRegularAction;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.regularActions.RegularAction;
import ar.edu.unrc.dc.starfighter.model.factories.Factory;
import ar.edu.unrc.dc.starfighter.model.factories.idGenerators.IdGenerator;

/**
 * Factory for creating Grunt enemy entities.
 * Grunts are easy difficulty enemies with basic stats.
 */
public class GruntFactory implements Factory<Enemy>{
    private final IdGenerator idGenerator;

    private final int maxHealth = 100;
    private final int armour = 1;
    private final int regeneration = 1;
    private final int vision = 5;

    /**
     * Creates a GruntFactory with the specified ID generator.
     *
     * @param idGenerator the ID generator for enemy creation
     */
    public GruntFactory(IdGenerator idGenerator) {
        this.idGenerator = idGenerator;
    }

    /**
     * Creates a new Grunt enemy with predefined stats and behaviors.
     *
     * @return a new Enemy instance representing a Grunt
     */
    @Override 
    public Enemy create() {
        int id = idGenerator.nextId();

        String name = "Grunt";
        EnemyStats stats = new EnemyStats(maxHealth, armour, regeneration, vision);
        PreemptiveAction preemptiveAction = new GruntPreemptiveAction();
        RegularAction regularAction = new GruntRegularAction();

        return new Enemy(id, name, stats, preemptiveAction, regularAction);
    }

    /**
     * Gets the product name for this factory.
     *
     * @return "Grunt Enemy"
     */
    @Override
    public String getProductName() {
        return "Grunt Enemy";
    }
}
