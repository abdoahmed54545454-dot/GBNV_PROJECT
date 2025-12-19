package models.characters;

import models.weapons.MagicStaff;
import models.weapons.Pistol;
import models.weapons.SniperRifle;

public class Mage extends Fighter {

    public Mage(double x, double y) {
        // x, y, width(50), height(50), Health(80), Speed(4.0)
        // Mages are usually faster but have less health than Warriors
        super(x, y, 50, 50, 80, 4.0);
        
        // Equip the Magic Staff
        this.setWeapon(new MagicStaff());
        this.addWeapon(new Pistol());
        this.addWeapon(new SniperRifle());
    }

    @Override
    public void update() {
        // Keep the weapon logic running
        super.update();
    }
}