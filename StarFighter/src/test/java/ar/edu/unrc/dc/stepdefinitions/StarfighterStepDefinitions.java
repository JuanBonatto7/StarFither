package ar.edu.unrc.dc.stepdefinitions;

import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.commands.starfighterActCommands.FireCommand;
import ar.edu.unrc.dc.starfighter.model.commands.starfighterActCommands.MoveCommand;
import ar.edu.unrc.dc.starfighter.model.commands.starfighterActCommands.PassCommand;
import ar.edu.unrc.dc.starfighter.model.commands.starfighterActCommands.PowerCommand;
import ar.edu.unrc.dc.starfighter.model.entities.starfighter.Starfighter;
import ar.edu.unrc.dc.starfighter.model.equipment.armours.Armour;
import ar.edu.unrc.dc.starfighter.model.factories.weapons.RocketWeaponFactory;
import ar.edu.unrc.dc.starfighter.model.factories.weapons.SnipeWeaponFactory;
import ar.edu.unrc.dc.starfighter.model.factories.weapons.SplitterWeaponFactory;
import ar.edu.unrc.dc.starfighter.model.factories.weapons.SpreadWeaponFactory;
import ar.edu.unrc.dc.starfighter.model.factories.weapons.StandardWeaponFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Step definitions for Starfighter-related scenarios.
 */
public class StarfighterStepDefinitions {

    private final TestContext context;

    public StarfighterStepDefinitions(TestContext context) {
        this.context = context;
    }

    private Starfighter getStarfighter() {
        GameModel gameModel = context.getGameModel();
        Starfighter starfighter = gameModel.getGameState().getStarfighter();
        assertNotNull(starfighter, "Starfighter not found in game state");
        return starfighter;
    }

    @Given("the Starfighter has {int} energy")
    public void theStarfighterHasEnergy(Integer energy) {
        getStarfighter().setCurrentEnergy(energy);
    }

    @When("the Starfighter moves with delta \\({int}, {int}\\)")
    public void theStarfighterMovesWithDelta(Integer deltaRow, Integer deltaColumn) throws Exception {
        GameModel gameModel = context.getGameModel();
        MoveCommand moveCommand = new MoveCommand(gameModel);
        moveCommand.setDelta(deltaRow, deltaColumn);
        moveCommand.execute();
    }

    @Then("the Starfighter should have {int} energy")
    public void theStarfighterShouldHaveEnergy(Integer expectedEnergy) {
        Starfighter starfighter = getStarfighter();
        assertEquals(expectedEnergy, starfighter.getCurrentEnergy(),
            String.format("Expected Starfighter to have %d energy but found %d", 
                expectedEnergy, starfighter.getCurrentEnergy()));
    }

    @Given("the Starfighter has {int} health")
    public void theStarfighterHasHealth(Integer health) {
        getStarfighter().setCurrentHealth(health);
    }

    @Then("the Starfighter should have {int} health")
    public void theStarfighterShouldHaveHealth(Integer expectedHealth) {
        Starfighter starfighter = getStarfighter();
        assertEquals(expectedHealth, starfighter.getCurrentHealth(),
            String.format("Expected Starfighter to have %d health but found %d", 
                expectedHealth, starfighter.getCurrentHealth()));
    }

    @When("the Starfighter uses pass command")
    public void theStarfighterUsesPassCommand() throws Exception {
        GameModel gameModel = context.getGameModel();
        PassCommand passCommand = new PassCommand(gameModel);
        passCommand.execute();
    }

    @Given("the Starfighter has {int} health regeneration")
    public void theStarfighterHasHealthRegeneration(Integer expectedHealthRegen) {
        Starfighter starfighter = getStarfighter();
        assertEquals(expectedHealthRegen, starfighter.getHealthRegen());
    }

    @Given("the Starfighter has {int} energy regeneration")
    public void theStarfighterHasEnergyRegeneration(Integer expectedEnergyRegen) {
        Starfighter starfighter = getStarfighter();
        assertEquals(expectedEnergyRegen, starfighter.getEnergyRegen());
    }

    @When("the Starfighter uses power")
    public void theStarfighterUsesPower() throws Exception {
        GameModel gameModel = context.getGameModel();
        PowerCommand powerCommand = new PowerCommand(gameModel);
        powerCommand.execute();
    }

    @When("the Starfighter tries to use power")
    public void theStarfighterTriesToUsePower() throws Exception {
        GameModel gameModel = context.getGameModel();
        PowerCommand powerCommand = new PowerCommand(gameModel);
        
        try {
            powerCommand.execute();
            fail("Expected power command to fail due to insufficient energy");
        } catch (Exception e) {
            // Expected exception
        }
    }

    @Then("the power command should fail")
    public void thePowerCommandShouldFail() {
        // Validation already done in the When step
    }

    @When("the Starfighter fires")
    public void theStarfighterFires() throws Exception {
        GameModel gameModel = context.getGameModel();
        FireCommand fireCommand = new FireCommand(gameModel);
        fireCommand.execute();
    }

    @Given("the Starfighter has the {word}")
    public void theStarfighterHasTheEquipment(String equipmentName) {
        GameModel gameModel = context.getGameModel();
        Starfighter starfighter = getStarfighter();
        
        switch (equipmentName) {
            case "StandardWeapon":
                starfighter.setWeapon(new StandardWeaponFactory().create());
                break;
            case "RocketWeapon":
                starfighter.setWeapon(new RocketWeaponFactory().create());
                break;
            case "SpreadWeapon":
                starfighter.setWeapon(new SpreadWeaponFactory().create());
                break;
            case "SnipeWeapon":
                starfighter.setWeapon(new SnipeWeaponFactory().create());
                break;
            case "SplitterWeapon":
                starfighter.setWeapon(new SplitterWeaponFactory().create());
                break;
            case "RecallPower":
                starfighter.setPower(gameModel.getRegistry().getPower("1"));
                break;
            case "RepairPower":
                starfighter.setPower(gameModel.getRegistry().getPower("2"));
                break;
            case "OrbitalStrikePower":
                starfighter.setPower(gameModel.getRegistry().getPower("5"));
                break;
            case "DeployDronesPower":
                starfighter.setPower(gameModel.getRegistry().getPower("4"));
                break;
            case "OverchargePower":
                starfighter.setPower(gameModel.getRegistry().getPower("3"));
                break;
            default:
                fail("Unknown equipment: " + equipmentName);  
        }
        starfighter.recomputeCombinedStats();
    }

    

    @Given("the Starfighter spawn position is at [{int},{int}]")
    public void theStarfighterSpawnPositionIsAt(Integer row, Integer col) {
        GameModel gameModel = context.getGameModel();
        Tuple<Integer, Integer> spawnPosition = new Tuple<>(row, col);
        gameModel.getGameState().setSpawnPosition(spawnPosition);
    }

    @Given("the Starfighter has {int} armour")
    public void theStarfighterHasArmour(Integer armour) {
        getStarfighter().setArmour(armour);
    }

    @Given("the Starfighter has {int} move")
    public void theStarfighterHasMove(Integer move) {
        Starfighter starfighter = getStarfighter();
        assertEquals(move, starfighter.getMove());
    }

    @When("the Starfighter moves to [{int},{int}]")
    public void theStarfighterMovesTo(Integer targetRow, Integer targetCol) throws Exception {
        GameModel gameModel = context.getGameModel();
        Tuple<Integer, Integer> currentPosition = gameModel.getGameState().getStarfighterPosition();
        assertNotNull(currentPosition, "Starfighter position not found");
        
        int deltaRow = targetRow - currentPosition.getFirst();
        int deltaColumn = targetCol - currentPosition.getSecond();
        
        MoveCommand moveCommand = new MoveCommand(gameModel);
        moveCommand.setDelta(deltaRow, deltaColumn);
        moveCommand.execute();
    }

    @Then("the Starfighter should be at [{int},{int}]")
    public void theStarfighterShouldBeAt(Integer expectedRow, Integer expectedCol) {
        verifyStarfighterPosition(expectedRow, expectedCol);
    }

    @Then("the Starfighter should be at position \\({int}, {int}\\)")
    public void theStarfighterShouldBeAtPosition(Integer expectedRow, Integer expectedCol) {
        verifyStarfighterPosition(expectedRow, expectedCol);
    }

    private void verifyStarfighterPosition(Integer expectedRow, Integer expectedCol) {
        GameModel gameModel = context.getGameModel();
        Tuple<Integer, Integer> currentPosition = gameModel.getGameState().getStarfighterPosition();
        assertNotNull(currentPosition, "Starfighter position not found");
        
        assertEquals(expectedRow, currentPosition.getFirst(),
            String.format("Expected Starfighter at row %d but found at row %d", expectedRow, currentPosition.getFirst()));
        assertEquals(expectedCol, currentPosition.getSecond(),
            String.format("Expected Starfighter at column %d but found at column %d", expectedCol, currentPosition.getSecond()));
    }
}
