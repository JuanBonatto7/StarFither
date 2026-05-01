package ar.edu.unrc.dc.starfighter.model.entities.enemies;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import ar.edu.unrc.dc.starfighter.model.Registry;
import ar.edu.unrc.dc.starfighter.model.factories.Factory;
import ar.edu.unrc.dc.starfighter.model.factories.enemies.CarrierFactory;
import ar.edu.unrc.dc.starfighter.model.factories.enemies.FighterFactory;
import ar.edu.unrc.dc.starfighter.model.factories.enemies.GruntFactory;
import ar.edu.unrc.dc.starfighter.model.factories.enemies.InterceptorFactory;
import ar.edu.unrc.dc.starfighter.model.factories.enemies.PylonFactory;
import ar.edu.unrc.dc.starfighter.model.factories.idGenerators.IdGenerator;

/**
 * Registry of enemy factories organized by difficulty level.
 * Stores enemy factories and allows retrieval filtered by category.
 */
public class EnemyRegistry {
    private final Registry<Factory<Enemy>> enemyFactories;
    private final Registry<EnemyDifficultyType> enemyDifficulties;
    private final Map<EnemyDifficultyType, List<Factory<Enemy>>> factoriesByDifficulty;

    /**
     * Creates the enemy registry and initializes all enemy factories.
     *
     * @param idGenerator the ID generator for enemy creation
     */
    public EnemyRegistry(IdGenerator idGenerator) {
        this.enemyFactories = new Registry<>();
        this.enemyDifficulties = new Registry<>();
        this.factoriesByDifficulty = new HashMap<>();
        
        initializeDifficultyLists();
        registerAllEnemies(idGenerator);
    }

    /**
     * Initializes empty lists for each difficulty level.
     */
    private void initializeDifficultyLists() {
        for (EnemyDifficultyType difficulty : EnemyDifficultyType.values()) {
            factoriesByDifficulty.put(difficulty, new ArrayList<>());
        }
    }

    /**
     * Registers all enemy types with their respective factories and difficulties.
     *
     * @param idGenerator the ID generator for enemy creation
     */
    private void registerAllEnemies(IdGenerator idGenerator) {
        register("grunt", new GruntFactory(idGenerator), EnemyDifficultyType.EASY);
        register("interceptor", new InterceptorFactory(idGenerator), EnemyDifficultyType.EASY);
        register("fighter", new FighterFactory(idGenerator), EnemyDifficultyType.MEDIUM);
        register("carrier", new CarrierFactory(idGenerator), EnemyDifficultyType.HARD);
        register("pylon", new PylonFactory(idGenerator), EnemyDifficultyType.HARD);
    }

    /**
     * Registers an enemy factory with its associated difficulty.
     *
     * @param key the registry key for the enemy
     * @param factory the factory to create the enemy
     * @param difficulty the difficulty level of the enemy
     */
    private void register(String key, Factory<Enemy> factory, EnemyDifficultyType difficulty) {
        enemyFactories.register(key, factory);
        enemyDifficulties.register(key, difficulty);
        factoriesByDifficulty.get(difficulty).add(factory);
    }

    public Factory<Enemy> get(String key) {
        return enemyFactories.get(key);
    }

    public EnemyDifficultyType getDifficulty(String key) {
        return enemyDifficulties.get(key);
    }

    public List<Factory<Enemy>> getAll() {
        return new ArrayList<>(enemyFactories.getAll());
    }

    public List<Factory<Enemy>> getByDifficulty(EnemyDifficultyType difficulty) {
        return new ArrayList<>(factoriesByDifficulty.get(difficulty));
    }
}
