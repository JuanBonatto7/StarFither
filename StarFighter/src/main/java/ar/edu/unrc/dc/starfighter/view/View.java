package ar.edu.unrc.dc.starfighter.view;

import ar.edu.unrc.dc.starfighter.model.GameModel;

/**
 * Interface for game view implementations.
 * Defines contract for rendering game state and handling user input/output.
 */
public interface View {
    void printMessage(String message);
    void render(GameModel model);
    void showError(String message);
    String getUserInput();
}
