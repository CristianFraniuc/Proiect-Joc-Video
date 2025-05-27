package object;

import main.GamePanel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.IOException;
import java.util.Objects;

public class Key extends SuperObject{

    public boolean taken;
    public Key(GamePanel gp) {
        this.gp = gp;
        name = "Key";
        collision = false;
        solidArea.height = gp.tileSize;
        solidArea.width = gp.tileSize;
        sizeX = 0.3;
        sizeY = 0.5;
        try {
            F1 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Objects/Key.png")));
        } catch (IOException e) {
            e.notify();
        }
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        taken = false;
        image = F1;
    }

    public void draw(Graphics2D g2, GamePanel gp) {
        if(!taken)
            super.draw(g2, gp);
    }
}
