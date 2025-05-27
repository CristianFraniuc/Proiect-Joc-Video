package entity;

import main.GamePanel;

import java.awt.*;

public class Goblin extends Monster {

    public Goblin(GamePanel gp) {
        super(gp);
        setDefaultValues();
        getImage();
    }
    public void setDefaultValues() {

        sizeX = gp.tileSize - 8;
        sizeY = gp.tileSize + 16;
        giveScore = 60;

        solidArea = new Rectangle(16, 20, sizeX-36, sizeY-40);
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        speed = 3;
        currentLife = 20;
        maxLife = currentLife;
        damage = 6;

        image = down__F1;
    }

    public void getImage() {
        super.getImage("Goblin");
    }

    public void update() {

        super.update();
    }

    public void draw(Graphics2D g2) {
        super.draw(g2);
    }

}
