package models.weapons;

import models.Projectile;

public class Pistol extends Weapon {

    public Pistol() {
        // Name, Damage, Speed, Cooldown, MaxAmmo
        super("Pistol", 15, 12.0, 500, 12); 
    }

    // --- CHANGE IS HERE: Now PUBLIC ---
    @Override
    public Projectile createProjectile(double x, double y, double dirX, double dirY) {
        // Create the bullet using the Pistol's stats
        return new Projectile(x, y, dirX, dirY, this.projectileSpeed, this.damage);
    }
}