package object;

import main.GamePanel;

import java.awt.*;

public class MovementPotion extends SuperObject {
    int increaseSpeed = 2;
    public boolean taken;
    public MovementPotion(GamePanel gp) {
        this.gp = gp;
        name = "Movement_Potion";
        taken = false;
    }

    @Override
    public void draw(Graphics2D g2, GamePanel gp) {}
}

