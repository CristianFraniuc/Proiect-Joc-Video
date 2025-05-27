package object;

import main.GamePanel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.IOException;
import java.util.Objects;

public class Chest extends SuperObject{

    public boolean opened = false;

    public Chest(GamePanel gp) {
        this.gp = gp;
        name = "Chest";
        collision = true;
        solidArea.height = gp.tileSize;
        solidArea.width = gp.tileSize;
        sizeX = 1;
        sizeY = 1;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        getImage();
        image = F1;
    }

    public void getImage() {
        try {
            F1 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Objects/Chest(Unopened).png")));
            F2 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Objects/Chest(Opened).png")));
        } catch (IOException e) {
            e.notify();
        }
    }

    public void draw(Graphics2D g2, GamePanel gp) {
        super.draw(g2, gp);
    }
}
