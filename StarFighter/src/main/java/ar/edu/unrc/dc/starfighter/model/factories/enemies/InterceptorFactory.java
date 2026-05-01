package ar.edu.unrc.dc.starfighter.model.factories.enemies;

import ar.edu.unrc.dc.starfighter.model.entities.enemies.Enemy;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.EnemyStats;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.preemptiveActions.InterceptorPreemptiveAction;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.preemptiveActions.PreemptiveAction;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.regularActions.InterceptorRegularAction;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.regularActions.RegularAction;
import ar.edu.unrc.dc.starfighter.model.factories.Factory;
import ar.edu.unrc.dc.starfighter.model.factories.idGenerators.IdGenerator;

/**
 * Factory for creating Interceptor enemy entities.
 * Interceptors are easy difficulty enemies with low maxHealth but basic capabilities.
 */
public class InterceptorFactory implements Factory<Enemy>{
    private final IdGenerator idGenerator;

    private final int maxHealth = 50;
    private final int armour = 0;
    private final int regeneration = 0;
    private final int vision = 5;

    /**
     * Creates an InterceptorFactory with the specified ID generator.
     *
     * @param idGenerator the ID generator for enemy creation
     */
    public InterceptorFactory(IdGenerator idGenerator) {
        this.idGenerator = idGenerator;
    }

    /**
     * Creates a new Interceptor enemy with predefined stats and behaviors.
     *
     * @return a new Enemy instance representing an Interceptor
     */
    @Override 
    public Enemy create() {
        int id = idGenerator.nextId();

        String name = "Interceptor";
        EnemyStats stats = new EnemyStats(maxHealth, armour, regeneration, vision);
        PreemptiveAction preemptiveAction = new InterceptorPreemptiveAction();
        RegularAction regularAction = new InterceptorRegularAction();

        return new Enemy(id, name, stats, preemptiveAction, regularAction);
    }

    /**
     * Gets the product name for this factory.
     *
     * @return "Interceptor Enemy"
     */
    @Override
    public String getProductName() {
        return "Interceptor Enemy";
    }
}
