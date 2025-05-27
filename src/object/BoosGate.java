package object;

import main.GamePanel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.IOException;
import java.util.Objects;

public class BoosGate extends SuperObject{

    public BoosGate(GamePanel gp) {
        this.gp = gp;
        name = "BossGate";
        collision = true;
        solidArea.height = 2 * gp.tileSize;
        solidArea.width = gp.tileSize;
        sizeX = 1;
        sizeY = 2;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        getImage();
        image = F1;
    }

    public void getImage() {
        try {
            F1__UP = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Objects/BossGate(Close)__W.png")));
            F2__UP = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Objects/BossGate(Open)__W.png")));
            F1__DOWN = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Objects/BossGate(Close)__S.png")));
            F2__DOWN = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Objects/BossGate(Open)__S.png")));
            F1__LEFT = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Objects/BossGate(Close)__A.png")));
            F2__LEFT = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Objects/BossGate(Open)__A.png")));
            F1__RIGHT = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Objects/BossGate(Close)__D.png")));
            F2__RIGHT = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Objects/BossGate(Open)__D.png")));
        } catch (IOException e) {
            e.notify();
        }
    }

    public void draw(Graphics2D g2, GamePanel gp) {
        super.draw(g2, gp);
    }
}
