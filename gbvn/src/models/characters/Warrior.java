package models.characters;

import models.weapons.*;
import models.characters.*;


public class Warrior extends Fighter {

    public Warrior(double x, double y) {
        // Init Fighter: x, y, width(60), height(60), Health(150), Speed(3.0)
        // This now works because we updated Fighter!
        super(x, y, 60, 60, 150, 3.0);
        
        // Equip the Warrior's specific weapon
        this.addWeapon(new Pistol());
        this.addWeapon(new SniperRifle());
        this.addWeapon(new MagicStaff());
    }

    @Override
    public void update() {
        // FIX 3: CRITICAL! You must call super.update()
        // If you don't do this, the weapon will never reload.
        super.update();
        
        // Add specific Warrior animation logic here later if needed
    }
}