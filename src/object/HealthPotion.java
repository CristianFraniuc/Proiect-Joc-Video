package object;

import main.GamePanel;

import java.awt.*;

public class HealthPotion extends SuperObject{
    int increaseHealth = 25;
    public boolean taken;
    public HealthPotion(GamePanel gp) {
        this.gp = gp;
        name = "Health_Potion";
        taken = false;
    }

    @Override
    public void draw(Graphics2D g2, GamePanel gp) {}
}
