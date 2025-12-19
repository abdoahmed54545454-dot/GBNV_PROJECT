package models.characters;

import models.weapons.MagicStaff;
import models.weapons.Pistol;
import models.weapons.SniperRifle;

public class Sniper extends Fighter {

    public Sniper(double x, double y) {
        // x, y
        // Width: 40, Height: 40 (Standard size)
        // Health: 70 (Lower health, "Glass Cannon")
        // Speed: 3.5 (Decent mobility to reposition)
        super(x, y, 40, 40, 70, 3.5);
        
        // Equip the Sniper Rifle
        this.addWeapon(new SniperRifle());
        this.setWeapon(new MagicStaff());
        this.addWeapon(new Pistol());
    }

    @Override
    public void update() {
        // Critical: Keep the reload logic running
        super.update();
    }
}