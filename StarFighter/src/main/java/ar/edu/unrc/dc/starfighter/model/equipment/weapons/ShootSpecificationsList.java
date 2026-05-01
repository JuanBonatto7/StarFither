package ar.edu.unrc.dc.starfighter.model.equipment.weapons;

import java.util.ArrayList;
import java.util.List;

/**
 * Container for a list of shoot specifications.
 * Manages multiple shoot configurations for weapons.
 */
public class ShootSpecificationsList {
    private List<ShootSpecifics> shootSpecifications;

    /**
     * Creates an empty shoot specifications list.
     */
    public ShootSpecificationsList() {
        shootSpecifications = new ArrayList<>();
    }

    public void addSpecification(ShootSpecifics shootSpecifics) {
        shootSpecifications.add(shootSpecifics);
    }

    public List<ShootSpecifics> getSpecifications() {
        return shootSpecifications;
    }
}
