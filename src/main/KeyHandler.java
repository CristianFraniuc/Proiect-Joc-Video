package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class    KeyHandler implements KeyListener {

    // WASD Keys
    public boolean W_Pressed, S_Pressed, A_Pressed, D_Pressed;

    // J Key
    public boolean J_Pressed;

    public boolean K_Pressed;

    public boolean E_Pressed;

    public boolean Q_Pressed;
    // Arrow Keys
    public boolean KP_UP_Pressed, KP_DOWN_Pressed, KP_LEFT_Pressed, KP_RIGHT_Pressed;

    // SPACE Key
    public boolean SPACE_Pressed;

    // P Key
    public boolean P_Pressed;

    // ENTER Key
    public boolean ENTER_Pressed;

    // TAB Key
    public boolean TAB_Pressed;

    public boolean SHIFT_Pressed;

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {

        int code = e.getKeyCode();

        if(code == KeyEvent.VK_W) {
            W_Pressed = true;
        }
        if(code == KeyEvent.VK_S) {
            S_Pressed = true;
        }
        if(code == KeyEvent.VK_A) {
            A_Pressed = true;
        }
        if(code == KeyEvent.VK_D) {
            D_Pressed = true;
        }
        if(code == KeyEvent.VK_J) {
            J_Pressed = true;
        }
        if(code == KeyEvent.VK_K) {
            K_Pressed = true;
        }
        if(code == KeyEvent.VK_E) {
            E_Pressed = true;
        }
        if(code == KeyEvent.VK_Q) {
            Q_Pressed = true;
        }
        if(code == KeyEvent.VK_SPACE) {
            SPACE_Pressed = true;
        }
        if(code == KeyEvent.VK_P) {
            P_Pressed = true;
        }
        if(code == KeyEvent.VK_KP_UP) {
            KP_UP_Pressed = true;
        }
        if(code == KeyEvent.VK_KP_DOWN) {
            KP_DOWN_Pressed = true;
        }
        if(code == KeyEvent.VK_KP_LEFT) {
            KP_LEFT_Pressed = true;
        }
        if(code == KeyEvent.VK_KP_RIGHT) {
            KP_RIGHT_Pressed = true;
        }
        if(code == KeyEvent.VK_ENTER) {
            ENTER_Pressed = true;
        }
        if(code == KeyEvent.VK_TAB) {
            TAB_Pressed = true;
        }
        if(code == KeyEvent.VK_SHIFT) {
            SHIFT_Pressed = true;
        }
//        if(code == KeyEvent.VK_P){
//            if(gp.gameState == gp.playState){
//                gp.gameState = gp.pauseState;
//            }
//            else if(gp.gameState == gp.pauseState) {
//                gp.gameState = gp.playState;
//            }
//        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

        int code = e.getKeyCode();

        if(code == KeyEvent.VK_W) {
            W_Pressed = false;
        }
        if(code == KeyEvent.VK_S) {
            S_Pressed = false;
        }
        if(code == KeyEvent.VK_A) {
            A_Pressed = false;
        }
        if(code == KeyEvent.VK_D) {
            D_Pressed = false;
        }
        if(code == KeyEvent.VK_J) {
            J_Pressed = false;
        }
        if(code == KeyEvent.VK_K) {
            K_Pressed = false;
        }
        if(code == KeyEvent.VK_E) {
            E_Pressed = false;
        }
        if(code == KeyEvent.VK_Q) {
            Q_Pressed = false;
        }
        if(code == KeyEvent.VK_SPACE) {
            SPACE_Pressed = false;
        }
        if(code == KeyEvent.VK_P) {
            P_Pressed = false;
        }
        if(code == KeyEvent.VK_KP_UP) {
            KP_UP_Pressed = false;
        }
        if(code == KeyEvent.VK_KP_DOWN) {
            KP_DOWN_Pressed = false;
        }
        if(code == KeyEvent.VK_KP_LEFT) {
            KP_LEFT_Pressed = false;
        }
        if(code == KeyEvent.VK_KP_RIGHT) {
            KP_RIGHT_Pressed = false;
        }
        if(code == KeyEvent.VK_ENTER) {
            ENTER_Pressed = false;
        }
        if(code == KeyEvent.VK_TAB) {
            TAB_Pressed = false;
        }
        if(code == KeyEvent.VK_SHIFT) {
            SHIFT_Pressed = false;
        }
    }
}