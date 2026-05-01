package ar.edu.unrc.dc.starfighter.model.factories.enemies;

import ar.edu.unrc.dc.starfighter.model.entities.enemies.Enemy;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.EnemyStats;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.preemptiveActions.PreemptiveAction;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.preemptiveActions.PylonPreemptiveAction;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.regularActions.PylonRegularAction;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.regularActions.RegularAction;
import ar.edu.unrc.dc.starfighter.model.factories.Factory;
import ar.edu.unrc.dc.starfighter.model.factories.idGenerators.IdGenerator;

/**
 * Factory for creating Pylon enemy entities.
 * Pylons are hard difficulty enemies with very high maxHealth but no armour or regeneration.
 */
public class PylonFactory implements Factory<Enemy>{
    private final IdGenerator idGenerator;

    private final int maxHealth = 300;
    private final int armour = 0;
    private final int regeneration = 0;
    private final int vision = 5;

    /**
     * Creates a PylonFactory with the specified ID generator.
     *
     * @param idGenerator the ID generator for enemy creation
     */
    public PylonFactory(IdGenerator idGenerator) {
        this.idGenerator = idGenerator;
    }

    /**
     * Creates a new Pylon enemy with predefined stats and behaviors.
     *
     * @return a new Enemy instance representing a Pylon
     */
    @Override 
    public Enemy create() {
        int id = idGenerator.nextId();

        String name = "Pylon";
        EnemyStats stats = new EnemyStats(maxHealth, armour, regeneration, vision);
        PreemptiveAction preemptiveAction = new PylonPreemptiveAction();
        RegularAction regularAction = new PylonRegularAction();

        return new Enemy(id, name, stats, preemptiveAction, regularAction);
    }

    /**
     * Gets the product name for this factory.
     *
     * @return "Pylon Enemy"
     */
    @Override
    public String getProductName() {
        return "Pylon Enemy";
    }
}
