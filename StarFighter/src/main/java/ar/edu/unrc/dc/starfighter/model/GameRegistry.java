package ar.edu.unrc.dc.starfighter.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import ar.edu.unrc.dc.starfighter.model.equipment.armours.Armour;
import ar.edu.unrc.dc.starfighter.model.equipment.engines.Engine;
import ar.edu.unrc.dc.starfighter.model.equipment.weapons.StarfighterWeapon;
import ar.edu.unrc.dc.starfighter.model.factories.EquipmentFactory;
import ar.edu.unrc.dc.starfighter.model.factories.armours.HeavyPlatingFactory;
import ar.edu.unrc.dc.starfighter.model.factories.armours.LightPlatingFactory;
import ar.edu.unrc.dc.starfighter.model.factories.armours.MediumPlatingFactory;
import ar.edu.unrc.dc.starfighter.model.factories.armours.ReactiveArmourFactory;
import ar.edu.unrc.dc.starfighter.model.factories.engines.BoostEngineFactory;
import ar.edu.unrc.dc.starfighter.model.factories.engines.StandardEngineFactory;
import ar.edu.unrc.dc.starfighter.model.factories.engines.TacticalEngineFactory;
import ar.edu.unrc.dc.starfighter.model.factories.weapons.RocketWeaponFactory;
import ar.edu.unrc.dc.starfighter.model.factories.weapons.SnipeWeaponFactory;
import ar.edu.unrc.dc.starfighter.model.factories.weapons.SplitterWeaponFactory;
import ar.edu.unrc.dc.starfighter.model.factories.weapons.SpreadWeaponFactory;
import ar.edu.unrc.dc.starfighter.model.factories.weapons.StandardWeaponFactory;
import ar.edu.unrc.dc.starfighter.model.powers.DeployDronesPower;
import ar.edu.unrc.dc.starfighter.model.powers.OrbitalStrikePower;
import ar.edu.unrc.dc.starfighter.model.powers.OverchargePower;
import ar.edu.unrc.dc.starfighter.model.powers.Power;
import ar.edu.unrc.dc.starfighter.model.powers.RecallPower;
import ar.edu.unrc.dc.starfighter.model.powers.RepairPower;

/**
 * Central registry for all equipment factories and special powers available in the game.
 * Manages instantiation and retrieval of weapons, armours, engines, and powers through factory pattern.
 * This class is responsible for maintaining the available options for player equipment selection during setup phase.
 */
public class GameRegistry{
    
    private final Registry<EquipmentFactory<StarfighterWeapon>> weapons = new Registry<>();
    private final Registry<EquipmentFactory<Armour>> armours = new Registry<>();
    private final Registry<EquipmentFactory<Engine>> engines = new Registry<>();
    private final Registry<Power> powers = new Registry<>();

    /**
     * Initializes the game registry by registering all available factories and powers.
     * Each equipment type is indexed numerically for easy reference during setup phase.
     */
    public GameRegistry(){
        weapons.register("1", new StandardWeaponFactory());
        weapons.register("2", new SpreadWeaponFactory());
        weapons.register("3", new SnipeWeaponFactory());
        weapons.register("4", new RocketWeaponFactory());
        weapons.register("5", new SplitterWeaponFactory());
       
        armours.register("1", new LightPlatingFactory());
        armours.register("2", new MediumPlatingFactory());
        armours.register("3", new HeavyPlatingFactory());
        armours.register("4", new ReactiveArmourFactory());
       
        engines.register("1", new StandardEngineFactory());
        engines.register("2", new BoostEngineFactory());
        engines.register("3", new TacticalEngineFactory());
       
        
        powers.register("1", new RecallPower());
        powers.register("2", new RepairPower());
        powers.register("3", new OverchargePower());
        powers.register("4", new DeployDronesPower());
        powers.register("5", new OrbitalStrikePower());
    }

    /** Retrieves all available weapon factories. */
    public List<EquipmentFactory<StarfighterWeapon>> getOptionsWeapons() {
        return new ArrayList<>(weapons.getAll());
    }

    /** Retrieves all available armour factories. */
    public List<EquipmentFactory<Armour>> getOptionsArmours() {
        return new ArrayList<>(armours.getAll());
    }

    /** Retrieves all available engine factories. */
    public List<EquipmentFactory<Engine>> getOptionsEngines() {
        return new ArrayList<>(engines.getAll());
    }

    /** Retrieves all available special powers. */
    public List<Power> getOptionsPowers() {
        return new ArrayList<>(powers.getAll());
    }

    /** Gets weapon factory by index. */
    public EquipmentFactory<StarfighterWeapon> getWeaponFactory(String index) {
        return weapons.get(index);
    }

    /** Gets armour factory by index. */
    public EquipmentFactory<Armour> getArmourFactory(String index) {
        return armours.get(index);
    }

    /** Gets engine factory by index. */
    public EquipmentFactory<Engine> getEngineFactory(String index) {
        return engines.get(index);
    }

    /** Gets power by index. */
    public Power getPower(String index) {
        return powers.get(index);
    }

    /** Returns all registered weapon identifiers. */
    public Collection<String> getAvailableWeapons() {
        return weapons.getRegisteredKeys();
    }

    /** Returns all registered armour identifiers. */
    public Collection<String> getAvailableArmours() {
        return armours.getRegisteredKeys();
    }

    /** Returns all registered engine identifiers. */
    public Collection<String> getAvailableEngines() {
        return engines.getRegisteredKeys();
    }

    /** Returns all registered power identifiers. */
    public Collection<String> getAvailablePowers() {
        return powers.getRegisteredKeys();
    }

    /**
     * Checks if a weapon with the given key exists in the registry.
     * @param key The weapon identifier
     * @return true if weapon exists, false otherwise
     */
    public boolean hasWeapon(String key) {
        return weapons.get(key) != null;
    }

    /**
     * Checks if an armour with the given key exists in the registry.
     * @param key The armour identifier
     * @return true if armour exists, false otherwise
     */
    public boolean hasArmour(String key) {
        return armours.get(key) != null;
    }

    /**
     * Checks if an engine with the given key exists in the registry.
     * @param key The engine identifier
     * @return true if engine exists, false otherwise
     */
    public boolean hasEngine(String key) {
        return engines.get(key) != null;
    }

    /**
     * Checks if a power with the given key exists in the registry.
     * @param key The power identifier
     * @return true if power exists, false otherwise
     */
    public boolean hasPower(String key) {
        return powers.get(key) != null;
    }

}
