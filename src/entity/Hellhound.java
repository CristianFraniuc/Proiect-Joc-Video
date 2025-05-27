package entity;

import main.GamePanel;

import java.awt.*;

public class Hellhound extends Monster{

    public Hellhound(GamePanel gp) {
        super(gp);

        setDefaultValues();
        getImage();
    }
    public void setDefaultValues() {

        sizeX = gp.tileSize;
        sizeY = gp.tileSize + 32;
        giveScore = 100;

        solidArea = new Rectangle(16, 20, sizeX-30, sizeY-60);
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        speed = 3;
        maxLife = 30;
        currentLife = maxLife;
        damage = 12;

        image = down__F1;
    }

    public void getImage() {
        super.getImage("Hellhound");
    }

    public void update() {

        super.update();
    }

    public void draw(Graphics2D g2) {
        if(this.direction.equals("up") || this.direction.equals("down")) {
            sizeX = gp.tileSize;
            sizeY = gp.tileSize + 32;
            solidArea.width = sizeX-30;
            solidArea.height = sizeY-60;
        }
        if(this.direction.equals("left") || this.direction.equals("right")) {
            sizeX = gp.tileSize + 32;
            sizeY = gp.tileSize;
            solidArea.width = sizeX-60;
            solidArea.height = sizeY-30;
        }
        super.draw(g2);
    }
}
