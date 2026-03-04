package entity;

import main.GamePanel;
import main.KeyHandler;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Player extends Entity {

    GamePanel gp;
    KeyHandler keyH;

    private static final int CYCLE_DURATION = 40;
    private static final int SPRITE_SCALE = 4;

    private String lastDirection = "front";

    public Player(GamePanel gp, KeyHandler keyH) {
        this.gp = gp;
        this.keyH = keyH;
        setDefaultValues();
        getPlayerImage();
    }

    public void setDefaultValues() {
        x = 100;
        y = 100;
        speed = 5;
        direction = "front";
        animationCounter = 0;
        animationFrame = 0;
        isMoving = false;
    }

    public void getPlayerImage() {
        try {
            frontIdle = ImageIO.read(new java.io.File("res/player/faun_frontIdle.png"));
            frontWalkR = ImageIO.read(new java.io.File("res/player/faun_frontWalkR.png"));
            frontWalkL = ImageIO.read(new java.io.File("res/player/faun_frontWalkL.png"));

            backIdle = ImageIO.read(new java.io.File("res/player/faun_backIdle.png"));
            backWalkR = ImageIO.read(new java.io.File("res/player/faun_backWalkR.png"));
            backWalkL = ImageIO.read(new java.io.File("res/player/faun_backWalkL.png"));

            leftIdle = ImageIO.read(new java.io.File("res/player/faun_fRightIdle.png"));
            leftWalkR = ImageIO.read(new java.io.File("res/player/faun_fRightWalkR.png"));
            leftWalkL = ImageIO.read(new java.io.File("res/player/faun_fRightWalkL.png"));

            rightIdle = ImageIO.read(new java.io.File("res/player/faun_fLeftIdle.png"));
            rightWalkR = ImageIO.read(new java.io.File("res/player/faun_fLeftWalkR.png"));
            rightWalkL = ImageIO.read(new java.io.File("res/player/faun_fLeftWalkL.png"));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void update() {

        boolean movementPressed = keyH.upPressed || keyH.downPressed || keyH.leftPressed || keyH.rightPressed;

        if (!movementPressed && isMoving) {
            isMoving = false;
            animationCounter = 0;
            animationFrame = 0;
        }

        if (movementPressed && !isMoving) {
            isMoving = true;
            animationCounter = CYCLE_DURATION / 4;
            animationFrame = 1;
        }

        if (keyH.upPressed) {
            direction = "back";
        } else if (keyH.downPressed) {
            direction = "front";
        } else if (keyH.leftPressed) {
            direction = "left";
        } else if (keyH.rightPressed) {
            direction = "right";
        }

        if (!direction.equals(lastDirection) && isMoving) {
            animationCounter = CYCLE_DURATION / 4;
            animationFrame = 1;
            lastDirection = direction;
        }

        if (isMoving) {

            animationCounter++;

            if (animationCounter >= CYCLE_DURATION) {
                animationCounter = 0;
            }

            int phaseLength = CYCLE_DURATION / 4;
            int phase = animationCounter / phaseLength;

            switch (phase) {
                case 0:
                    animationFrame = 0;
                    break;
                case 1:
                    animationFrame = 1;
                    break;
                case 2:
                    animationFrame = 0;
                    break;
                case 3:
                    animationFrame = 2;
                    break;
            }
        }

        float moveX = 0;
        float moveY = 0;

        if (keyH.upPressed) moveY -= 1;
        if (keyH.downPressed) moveY += 1;
        if (keyH.leftPressed) moveX -= 1;
        if (keyH.rightPressed) moveX += 1;

        if (moveX != 0 && moveY != 0) {
            moveX *= 0.707f;
            moveY *= 0.707f;
        }

        x += (int) (moveX * speed);
        y += (int) (moveY * speed);
    }

    private BufferedImage getCurrentSprite() {

        BufferedImage sprite = null;

        switch (direction) {

            case "front":
                if (isMoving) {
                    switch (animationFrame) {
                        case 0: sprite = frontIdle; break;
                        case 1: sprite = frontWalkR; break;
                        case 2: sprite = frontWalkL; break;
                    }
                } else {
                    sprite = frontIdle;
                }
                break;

            case "back":
                if (isMoving) {
                    switch (animationFrame) {
                        case 0: sprite = backIdle; break;
                        case 1: sprite = backWalkR; break;
                        case 2: sprite = backWalkL; break;
                    }
                } else {
                    sprite = backIdle;
                }
                break;

            case "left":
                if (isMoving) {
                    switch (animationFrame) {
                        case 0: sprite = leftIdle; break;
                        case 1: sprite = leftWalkR; break;
                        case 2: sprite = leftWalkL; break;
                    }
                } else {
                    sprite = leftIdle;
                }
                break;

            case "right":
                if (isMoving) {
                    switch (animationFrame) {
                        case 0: sprite = rightIdle; break;
                        case 1: sprite = rightWalkR; break;
                        case 2: sprite = rightWalkL; break;
                    }
                } else {
                    sprite = rightIdle;
                }
                break;
        }

        return sprite;
    }

    public void draw(Graphics2D g2) {

        BufferedImage image = getCurrentSprite();

        if (image != null) {
            int scaledWidth = image.getWidth() * SPRITE_SCALE;
            int scaledHeight = image.getHeight() * SPRITE_SCALE;
            g2.drawImage(image, x, y, scaledWidth, scaledHeight, null);
        } else {
            g2.setColor(Color.white);
            g2.fillRect(x, y, gp.tileSize, gp.tileSize);
        }
    }

    public void draw() {
    }
}