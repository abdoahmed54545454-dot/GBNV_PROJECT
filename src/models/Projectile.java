package models;

import javafx.geometry.Rectangle2D;

public class Projectile extends Entity {

    private double speed;
    private int damage;
    private double directionX; // 1 for right, -1 for left
    private double directionY; // Usually 0
    private boolean active;    // If false, the GameLoop will remove it

    public Projectile(double x, double y, double dirX, double dirY, double speed, int damage) {
        // x, y, width, height
        // We set the bullet size to 10x10 pixels here
        super(x, y, 20, 20); 
        
        this.directionX = dirX;
        this.directionY = dirY;
        this.speed = speed;
        this.damage = damage;
        this.active = true;
    }

    @Override
    public void update() {
        // 1. Move the projectile based on direction and speed
        this.x += directionX * speed;
        this.y += directionY * speed;

        // 2. Deactivate if it leaves the screen
        // Assuming a standard screen width of roughly 1400-1920
        if (x < -50 || x > 2000 || y < -50 || y > 1500) {
            this.active = false;
        }
    }

    // --- Getters ---
    public int getDamage() { 
        return damage; 
    }

    public boolean isActive() { 
        return active; 
    }

    public void deactivate() { 
        this.active = false; 
    }

	public double getDirectionX() {
		
		return directionX;
	}

	public double getSpeed() {
		return speed;
	}

	public void setSpeed(double speed) {
		this.speed = speed;
	}

	public double getDirectionY() {
		return directionY;
	}

	public void setDirectionY(double directionY) {
		this.directionY = directionY;
	}

	public void setDamage(int damage) {
		this.damage = damage;
	}

	public void setDirectionX(double directionX) {
		this.directionX = directionX;
	}

	public void setActive(boolean active) {
		this.active = active;
	}
	@Override
    public Rectangle2D getHitbox() {
        // Shrink the bullet hit area so it doesn't hit things "too early"
        double padding = width * 0.25; 
        
        return new Rectangle2D(
            x + padding, 
            y + padding, 
            width - (padding * 2), 
            height - (padding * 2)
        );
    }
	
	
}