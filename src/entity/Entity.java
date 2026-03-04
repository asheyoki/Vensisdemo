package entity;

import java.awt.image.BufferedImage;

public class Entity {

    public int x, y;
    public int speed;

    public BufferedImage frontIdle, frontWalkR, frontWalkL, backIdle, backWalkR, backWalkL,
            leftIdle, leftWalkR, leftWalkL, rightIdle, rightWalkR, rightWalkL;

    public String direction = "front"; // front, back, left, right

    // --- Animation Tracker --- //
    public int animationCounter = 0;
    public int animationFrame = 0;
    public boolean isMoving = false;
}