package ar.edu.unrc.dc.starfighter.model.commands.stageCommands;

import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.GameState;
import ar.edu.unrc.dc.starfighter.model.commands.Command;
import ar.edu.unrc.dc.starfighter.model.entities.Entity;
import ar.edu.unrc.dc.starfighter.model.entities.starfighter.Starfighter;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.Enemy;
import ar.edu.unrc.dc.starfighter.model.exceptions.GameRuleException;

/**
 * Stage command that updates vision information between starfighter and enemies.
 * Calculates Manhattan distance to determine mutual visibility each turn.
 */
public class EnemyVisionUpdateCommand extends Command {

    /**
     * Creates a command that updates enemy and starfighter vision states.
     *
     * @param model the game model
     */
    public EnemyVisionUpdateCommand(GameModel model) {
        super(model);
    }

    /**
     * Updates mutual visibility between starfighter and all active enemies.
     * Uses Manhattan distance to determine if each entity can see the other.
     *
     * @throws GameRuleException if game state is invalid
     */
    @Override
    public void execute() throws GameRuleException {
        GameState gameState = model.getGameState();
        if (gameState == null)
            return;

        Tuple<Integer, Integer> starfighterPosition = gameState.getStarfighterPosition();

        if (starfighterPosition == null) {
            return; 
        }

        Entity starfighterEntity = gameState.getEntityAt(starfighterPosition);

        Starfighter starfighter = (Starfighter) starfighterEntity;
        int starfighterVision = starfighter.getVision();

        for (Tuple<Integer, Integer> enemyPosition : gameState.getEnemyPositions()) {
            Entity entity = gameState.getEntityAt(enemyPosition);
            Enemy enemy = (Enemy) entity;

            // Calculate Manhattan distance
            int horizontalDistance = Math.abs(enemyPosition.getFirst() - starfighterPosition.getFirst());
            int verticalDistance = Math.abs(enemyPosition.getSecond() - starfighterPosition.getSecond());
            int distance = horizontalDistance + verticalDistance;

            boolean canSeeStarfighter = distance <= enemy.getVision();
            enemy.setCanSeeStarfighter(canSeeStarfighter);

            boolean seenByStarfighter = distance <= starfighterVision;
            enemy.setSeenByStarfighter(seenByStarfighter);
        }
    }
}
