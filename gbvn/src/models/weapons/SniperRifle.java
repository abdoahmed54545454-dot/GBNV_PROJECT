package models.weapons;

import models.Projectile;

public class SniperRifle extends Weapon {

    public SniperRifle() {
        // Name: "Sniper Rifle"
        // Damage: 50 (Very high, hits hard)
        // Speed: 25.0 (Very fast, almost instant hit)
        // Cooldown: 1500ms (1.5 seconds between shots)
        // Max Ammo: 5 (Low ammo capacity)
        super("Sniper Rifle", 50, 25.0, 1500, 5);
    }

    @Override
    public Projectile createProjectile(double x, double y, double dirX, double dirY) {
        // Create the high-speed projectile
        return new Projectile(x, y, dirX, dirY, this.projectileSpeed, this.damage);
    }
}