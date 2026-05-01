package ar.edu.unrc.dc.starfighter.model.commands.setupCommands;

import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.commands.Command;
import ar.edu.unrc.dc.starfighter.model.exceptions.GameRuleException;

/**
 * Command that processes equipment selection during setup phases.
 * Validates and applies the player's choice of weapon, armour, engine, or power system.
 */
public class SetupSelectCommand extends Command {
    private int option;

    /**
     * Creates an equipment selection command with initial option.
     *
     * @param model the game model
     * @param option the initially selected option index
     */
    public SetupSelectCommand(GameModel model, int option) {
        super(model);
        this.option = option;
    }

    public void setOption(int option) {
        this.option = option;
    }

    /**
     * Executes the equipment selection, applying the chosen option to the game state.
     * The option type is determined by the current setup phase state.
     *
     * @throws GameRuleException if not in equipment selection phase or option is invalid
     */
    @Override
    public void execute() throws GameRuleException {
        GameStateType state = model.getState();
        
        // Validaciones
        if (!isSetupState(state) || state == GameStateType.SETUP_SUMMARY) {
            throw new GameRuleException("Cannot select equipment. Not in equipment selection phase.");
        }
        if (option <= 0) {
            throw new GameRuleException("Option must be a positive number.");
        }
        
        String key = String.valueOf(option);
        switch (state) {
            case SETUP_WEAPON:
                if (!model.hasWeapon(key)) {
                    throw new GameRuleException("Invalid weapon option: " + option);
                }
                model.setSelectedWeaponIndex(option);
                break;
            case SETUP_ARMOUR:
                if (!model.hasArmour(key)) {
                    throw new GameRuleException("Invalid armour option: " + option);
                }
                model.setSelectedArmourIndex(option);
                break;
            case SETUP_ENGINE:
                if (!model.hasEngine(key)) {
                    throw new GameRuleException("Invalid engine option: " + option);
                }
                model.setSelectedEngineIndex(option);
                break;
            case SETUP_POWER:
                if (!model.hasPower(key)) {
                    throw new GameRuleException("Invalid power option: " + option);
                }
                model.setSelectedPowerIndex(option);
                break;
            default:
                break;
        }
    }

    private boolean isSetupState(GameStateType s) {
        return s == GameStateType.SETUP_WEAPON || 
               s == GameStateType.SETUP_ARMOUR ||
               s == GameStateType.SETUP_ENGINE || 
               s == GameStateType.SETUP_POWER ||
               s == GameStateType.SETUP_SUMMARY;
    }
}
