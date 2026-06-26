package com.yori3o.yo_trash.common.client.gui;


import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;



public class Bullshit {


    public static List<Bullshit> allBullshits = new ArrayList<>();

    public static List<Bullshit> activeBullshits = new ArrayList<>();


    public final SoundEvent SOUND_EVENT;

    public final Identifier IMAGE;

    public final int REAL_WIDTH;
    public final int REAL_HEIGHT;
    
    public int WIDTH;
    public int HEIGHT;
    
    public boolean enabled;

    public int x;
    public int y;
    
    public int ticksToLive;

    private static final Random RANDOM = new Random();

    private boolean moveRight;
    private boolean moveUp;

    private double xSpeed;
    private double ySpeed;


    public Bullshit(Identifier image, SoundEvent soundEvent, int width, int height) {
        SOUND_EVENT = soundEvent;
        IMAGE = image;
        REAL_WIDTH = (int)(width * 0.5f);
        REAL_HEIGHT = (int)(height * 0.5f);
        allBullshits.add(this);
    }

    public void enable() {
        Minecraft mc = Minecraft.getInstance();
        int screenWidth = mc.getWindow().getGuiScaledWidth();
        int screenHeight = mc.getWindow().getGuiScaledHeight();

        x = (int)((screenWidth - WIDTH) * RANDOM.nextDouble());
        y = (int)((screenHeight - HEIGHT) * RANDOM.nextDouble());

        xSpeed = (RANDOM.nextDouble() * 4f) + 1;
        ySpeed = (RANDOM.nextDouble() * 4f) + 1;

        WIDTH = (int)(REAL_WIDTH * (RANDOM.nextDouble() + 0.36));
        HEIGHT = (int)(REAL_HEIGHT * (RANDOM.nextDouble() + 0.36));

        if (!enabled) activeBullshits.add(this);

        enabled = true;
        ticksToLive = 4800;
    }

    public void remove() {
        enabled = false;
        activeBullshits.remove(this);
    }

    public void move() {
        checkForBounds();
        if (moveRight) {
            x += xSpeed;
        } else {
            x -= xSpeed;
        }
        if (moveUp) {
            y += ySpeed;
        } else {
            y -= ySpeed;
        }
    }

    private void checkForBounds() {
        Minecraft mc = Minecraft.getInstance();
        int screenWidth = mc.getWindow().getGuiScaledWidth();
        int screenHeight = mc.getWindow().getGuiScaledHeight();

        if (x < 0) {
            moveRight = true;
        }
        if (y < 0) {
            moveUp = true;
        }
        if (x > (screenWidth - WIDTH)) {
            moveRight = false;
        }
        if (y > (screenHeight - HEIGHT)) {
            moveUp = false;
        }
    }
    
}