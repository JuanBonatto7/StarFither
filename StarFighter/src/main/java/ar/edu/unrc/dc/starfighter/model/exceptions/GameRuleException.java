package ar.edu.unrc.dc.starfighter.model.exceptions;

/**
 * Exception thrown when a game rule is violated.
 * Used to signal invalid game state or actions that break the game's rules.
 */
public class GameRuleException extends Exception {
    
    /**
     * Creates a game rule exception with the specified message.
     *
     * @param message the detail message explaining the rule violation
     */
    public GameRuleException(String message){
        super(message);
    }
}
