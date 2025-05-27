package entity;

import main.GamePanel;

import java.awt.*;

public class Spider extends Monster{

    public Spider(GamePanel gp) {
        super(gp);

        setDefaultValues();
        getImage();
    }
    public void setDefaultValues() {
        sizeX = gp.tileSize;
        sizeY = gp.tileSize;
        giveScore = 30;

        solidArea = new Rectangle(16, 16, sizeX-30, sizeY-30);
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        speed = 2;
        maxLife = 10;
        currentLife = maxLife;
        damage = 5;

        this.image = down__F1;
    }

    public void getImage() {
        super.getImage("Spider");
    }

    public void update() {

        super.update();
    }

    public void draw(Graphics2D g2) {
        super.draw(g2);
    }

}
