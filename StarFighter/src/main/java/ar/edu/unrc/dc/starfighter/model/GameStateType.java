package ar.edu.unrc.dc.starfighter.model;

/**
 * Enum representing all possible states of the game during its lifecycle.
 * States progress sequentially from setup phase through active gameplay to completion.
 */
public enum GameStateType {
    /** Game has not been initialized */
    NOT_STARTED,
    /** Player selecting weapon during setup */
    SETUP_WEAPON,
    /** Player selecting armour during setup */
    SETUP_ARMOUR,
    /** Player selecting engine during setup */
    SETUP_ENGINE,
    /** Player selecting special power during setup */
    SETUP_POWER,
    /** Player reviewing selected equipment before starting game */
    SETUP_SUMMARY,
    /** Game is actively running */
    IN_GAME,
    /** Game has ended (player victory or defeat) */
    GAME_OVER
}
