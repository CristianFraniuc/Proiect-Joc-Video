package entity;

import main.GamePanel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

public class StatueGod extends Monster{

    private List<Projectile> projectiles;
    int fireCooldown = 0;

    public StatueGod(GamePanel gp) {
        super(gp);
        getImage();
        setDefaultValues();
        this.projectiles = new ArrayList<>();
    }

    public void setDefaultValues() {

        sizeX = 450;
        sizeY = 450;

        solidArea = new Rectangle(0, 0, sizeX, sizeY);
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        speed = 0;
        currentLife = 1;
        maxLife = currentLife;
        damage = 25;

        image = F1;
    }

    public void getImage() {
        try {
            F1 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Textures/StatueGod/StatueOfGod__F1.png")));
            F2 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Textures/StatueGod/StatueOfGod__F2.png")));
            up__F1 = F1;
            up__F2 = F2;
            down__F1 = F1;
            down__F2 = F2;
            left__F1 = F1;
            left__F2 = F2;
            right__F1 = F1;
            right__F2 = F2;
        } catch (IOException e) {
            e.notify();
        }
    }

    @Override
    public void update() {
        fireCooldown ++;
        if(fireCooldown >= 10 && fireCooldown < 60) {
            this.movementSpriteNumber = 2;
        }
        if (fireCooldown >= 60) {
            this.movementSpriteNumber = 1;
            fireProjectile();
            fireCooldown = 0; // fire every 60 frames
        }

        // Update projectiles
        for (Projectile p : projectiles) {
            p.update();
        }

        // Remove off-screen projectiles
//        projectiles.removeIf(p -> p.isOffScreen());
    }
    private void fireProjectile() {
        Random random = new Random();
        int X = random.nextInt(gp.tileSize, gp.currentLevel.generatedLv.board[gp.player.currentRoomY][gp.player.currentRoomX].roomCol * gp.tileSize - gp.tileSize);
        projectiles.add(new Projectile(X, worldY + 10, this.gp)); // fire downward from enemy's position
    }

    public List<Projectile> getProjectiles() {
        return projectiles;
    }

    @Override
    public void draw(Graphics2D g2) {
        super.draw(g2);
        for (Projectile p : projectiles) {
            p.draw(g2);
        }
    }
}
