package models.weapons;

import models.Projectile;

public class MagicStaff extends Weapon {

    public MagicStaff() {
        // Name, Damage(30), Speed(15.0), Cooldown(800ms), MaxAmmo(20)
        // FIX 1: Added maxAmmo (20) to the end
        super("Magic Staff", 30, 15.0, 800, 20);
    }

    // FIX 2: Override 'createProjectile', not 'shoot'
    @Override
    public Projectile createProjectile(double x, double y, double dirX, double dirY) {
        // Create the magic projectile
        return new Projectile(x, y, dirX, dirY, this.projectileSpeed, this.damage);
    }
}