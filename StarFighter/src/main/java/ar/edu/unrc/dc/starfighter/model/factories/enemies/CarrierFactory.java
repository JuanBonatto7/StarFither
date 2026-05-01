package ar.edu.unrc.dc.starfighter.model.factories.enemies;

import ar.edu.unrc.dc.starfighter.model.entities.enemies.Enemy;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.EnemyStats;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.preemptiveActions.CarrierPreemptiveAction;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.preemptiveActions.PreemptiveAction;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.regularActions.CarrierRegularAction;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.regularActions.RegularAction;
import ar.edu.unrc.dc.starfighter.model.factories.Factory;
import ar.edu.unrc.dc.starfighter.model.factories.idGenerators.IdGenerator;

/**
 * Factory for creating Carrier enemy entities.
 * Carriers are hard difficulty enemies with high maxHealth and armour.
 */
public class CarrierFactory implements Factory<Enemy>{
    private final IdGenerator idGenerator;

    private final int maxHealth = 200;
    private final int armour = 15;
    private final int regeneration = 10;
    private final int vision = 15;

    /**
     * Creates a CarrierFactory with the specified ID generator.
     *
     * @param idGenerator the ID generator for enemy creation
     */
    public CarrierFactory(IdGenerator idGenerator) {
        this.idGenerator = idGenerator;
    }

    /**
     * Creates a new Carrier enemy with predefined stats and behaviors.
     *
     * @return a new Enemy instance representing a Carrier
     */
    @Override 
    public Enemy create() {
        int id = idGenerator.nextId();

        String name = "Carrier";
        EnemyStats stats = new EnemyStats(maxHealth, armour, regeneration, vision);
        PreemptiveAction preemptiveAction = new CarrierPreemptiveAction();
        RegularAction regularAction = new CarrierRegularAction();

        return new Enemy(id, name, stats, preemptiveAction, regularAction);
    }

    /**
     * Gets the product name for this factory.
     *
     * @return "Carrier Enemy"
     */
    @Override
    public String getProductName() {
        return "Carrier Enemy";
    }
}
