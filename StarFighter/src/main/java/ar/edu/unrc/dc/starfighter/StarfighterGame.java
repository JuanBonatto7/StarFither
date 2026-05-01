package ar.edu.unrc.dc.starfighter;

import ar.edu.unrc.dc.starfighter.controller.GameController;
import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.view.ConsoleView;

public class StarfighterGame {
    public static void main(String[] args) {
        GameModel model = new GameModel();
        ConsoleView view = new ConsoleView();
        GameController controller = new GameController(model, view);
        
        controller.start();
    }
}
