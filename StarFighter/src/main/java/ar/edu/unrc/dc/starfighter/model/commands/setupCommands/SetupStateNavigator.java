package ar.edu.unrc.dc.starfighter.model.commands.setupCommands;

import ar.edu.unrc.dc.starfighter.model.GameStateType;

/**
 * Utility class for navigating between setup states in a sequential manner.
 * Provides static methods to validate, index, and retrieve setup phase states.
 * Centralizes setup flow logic to avoid duplication across setup commands.
 */
public class SetupStateNavigator {
    
    /**
     * Checks if the given state is part of the setup phase.
     * 
     * @param state the game state to check
     * @return true if the state is a setup state, false otherwise
     */
    public static boolean isSetupState(GameStateType state) {
        return state == GameStateType.SETUP_WEAPON || 
               state == GameStateType.SETUP_ARMOUR ||
               state == GameStateType.SETUP_ENGINE || 
               state == GameStateType.SETUP_POWER ||
               state == GameStateType.SETUP_SUMMARY;
    }

    /**
     * Gets the index of a setup state in the setup sequence.
     * 
     * @param state the setup state
     * @return the index (0-4), or -1 if not a setup state
     */
    public static int getSetupIndex(GameStateType state) {
        switch (state) {
            case SETUP_WEAPON: return 0;
            case SETUP_ARMOUR: return 1;
            case SETUP_ENGINE: return 2;
            case SETUP_POWER: return 3;
            case SETUP_SUMMARY: return 4;
            default: return -1;
        }
    }

    /**
     * Gets the setup state at the given index in the setup sequence.
     * 
     * @param index the index (0-4)
     * @return the corresponding setup state, or NOT_STARTED if index is invalid
     */
    public static GameStateType getSetupStateFromIndex(int index) {
        switch (index) {
            case 0: return GameStateType.SETUP_WEAPON;
            case 1: return GameStateType.SETUP_ARMOUR;
            case 2: return GameStateType.SETUP_ENGINE;
            case 3: return GameStateType.SETUP_POWER;
            case 4: return GameStateType.SETUP_SUMMARY;
            default: return GameStateType.NOT_STARTED;
        }
    }
}
