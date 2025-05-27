package object;

import main.GamePanel;

import java.awt.*;

public class Gate extends SuperObject{


    public Gate(GamePanel gp, String direction) {
        this.gp = gp;
        this.direction = direction;
        name = "Gate";

        if(direction.equals("W") || direction.equals("S")) {
            solidArea.height = 2 * gp.tileSize;
            solidArea.width = gp.tileSize;
            sizeX = 1;
            sizeY = 2;
        }
        if(direction.equals("A") || direction.equals("D")) {
            solidArea.height = gp.tileSize;
            solidArea.width = 2 * gp.tileSize;
            sizeX = 2;
            sizeY = 1;
        }
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
    }

    public void draw(Graphics2D g2, GamePanel gp) {
        super.draw(g2, gp);
    }
}
