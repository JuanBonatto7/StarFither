package ar.edu.unrc.dc.starfighter.model.services;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unrc.dc.starfighter.model.CollisionManager;
import ar.edu.unrc.dc.starfighter.model.GameState;
import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.entities.Entity;
import ar.edu.unrc.dc.starfighter.model.entities.projectiles.Projectile;
import ar.edu.unrc.dc.starfighter.model.instructions.MoveInstruction;

/**
 * Service responsible for moving projectiles (both friendly and enemy) across the game board.
 * Handles collision detection and damage calculation for projectile movement.
 */
public class ProjectileMovementService {
    
    private final GameState gameState;
    private final List<Tuple<Integer, Integer>> projectilePositions;

    /**
     * Creates a service for managing projectile movement during the board phase.
     *
     * @param gameState the current game state
     * @param projectilePositions positions of all active projectiles
     */
    public ProjectileMovementService(GameState gameState, List<Tuple<Integer, Integer>> projectilePositions) {
        this.gameState = gameState;
        this.projectilePositions = projectilePositions;
    }

    /**
     * Moves all active projectiles following their movement vectors.
     * Handles collisions and removes projectiles that exit the board.
     */
    public void moveAllProjectiles() {
        List<Tuple<Integer, Integer>> positionsToProcess = new ArrayList<>(projectilePositions);
        
        for (Tuple<Integer, Integer> position : positionsToProcess) {
            Entity entity = gameState.getEntityAt(position);
            if (entity != null ) {
                moveProjectile((Projectile) entity, position);
            }
        }
    }

    /**
     * Moves a single projectile in its direction vector, handling collisions and board boundaries.
     * Stops movement and destroys the projectile if it exits the board or is destroyed by collision.
     *
     * @param projectile the projectile to move
     * @param currentPosition the starting position of the projectile
     */
    private void moveProjectile(Projectile projectile, Tuple<Integer, Integer> currentPosition) {
        MoveInstruction moveInstruction = projectile.getMoveInstruction();

        for (Tuple<Integer, Integer> direction : moveInstruction.getDirections()) {
            Tuple<Integer, Integer> newPosition = new Tuple<>(
                currentPosition.getFirst() + direction.getFirst(),
                currentPosition.getSecond() + direction.getSecond()
            );

            if (!gameState.isValidPosition(newPosition)) {
                gameState.destroyEntityAt(currentPosition);
                return;
            }

            Entity targetEntity = gameState.getEntityAt(newPosition);
            
            if (targetEntity != null) {
            }
            
            CollisionManager.solveCollision(projectile, targetEntity);
            
            // Check and remove destroyed target entity first, before checking projectile
            if (targetEntity != null && targetEntity.isDestroyed()) {
                gameState.destroyEntityAt(newPosition);
            }
            
            if (projectile.isDestroyed()) {
                gameState.destroyEntityAt(currentPosition);
                return;
            }

            gameState.moveEntity(currentPosition, newPosition);
            currentPosition = newPosition;
        }
        
    }
}
