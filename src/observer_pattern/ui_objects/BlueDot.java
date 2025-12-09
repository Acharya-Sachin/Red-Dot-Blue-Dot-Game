package observer_pattern.ui_objects;

import java.awt.Color;
import java.awt.Graphics;

import javax.swing.Timer;

import observer_pattern.interfaces.BattlePanelOps;
import observer_pattern.listeners.RedDot_PropertyListener;
import observer_pattern.ui_control.BattlePanel;

public class BlueDot implements BattlePanelOps {
    private int x;
    private int y;
    private int redDotX, redDotY;
    private RedDot_PropertyListener redDotObserver;
    private BattlePanel battlePanel;
    private Timer moveTimer;
    private int dx = 3; // initial horizontal speed
    private int dy = 3; // initial vertical speed

    public BlueDot() {
    }

    public void setX(float x) {
        this.x = (int) x;
    }

    public void setY(float y) {
        this.y = (int) y;
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    // Implement the BattlePanelOps interface
    @Override
    public BattlePanel getBattlePanel() {
        return battlePanel;
    }

    @Override
    public void setBattlePanel(BattlePanel battlePanel) {
        this.battlePanel = battlePanel;
    }

    public int getRedDotX() {
        return redDotX;
    }

    public void setRedDotX(int newValue) {
        redDotX = newValue;
    }

    public int getRedDotY() {
        return redDotY;
    }

    public void setRedDotY(int newValue) {
        redDotY = newValue;
    }

    // Make the blueDot the observer of the redDot's position
    public void setRedDotPropertyListener(RedDot redDot) {
        redDotObserver = new RedDot_PropertyListener(this);
        redDot.addPropertyChangeListener(redDotObserver);

    }

    // method to start random movement of blue dot
public void startRandomMovement() {
    if (battlePanel == null || moveTimer != null) return;

    moveTimer = new javax.swing.Timer(60, e -> {
        int w = battlePanel.getWidth();
        int h = battlePanel.getHeight();
        int r = 15; // radius

        // initialize position to center if first time
        if (x == 0 && y == 0 && w > 0 && h > 0) {
            x = w / 2;
            y = h / 2;
        }

        // move
        x += dx;
        y += dy;

        if (x < r) {        // left wall
            x = r;
            dx = -dx;
        }
        if (x > w - r) {    // right wall
            x = w - r;
            dx = -dx;
        }
        if (y < r) {        // top wall
            y = r;
            dy = -dy;
        }
        if (y > h - r) {    // bottom wall
            y = h - r;
            dy = -dy;
        }

        battlePanel.repaint();
    });

    moveTimer.start();
}

    public void drawBlueDot(BattlePanel panel, Graphics g) {
        if( this.x == 0 && this.y == 0){
        setX(panel.getWidth() / 2);
        setY(panel.getHeight() / 2);
        }
        g.setColor(Color.BLUE);
        g.fillOval(this.x - 15, this.y - 15, 30, 30);

    }
}