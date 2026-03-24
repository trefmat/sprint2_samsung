package ru.samsung.gamestudio.characters;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import ru.samsung.gamestudio.Difficulty;

public class Bird {

    float x, y;
    float width, height;

    float velocityY;
    float flapVelocity = 700f;
    float gravity = 1800f;
    float maxFallSpeed = 900f;

    int frameIndex;
    int[] flapFrames;
    float flapAnimTime;
    float flapFrameDuration = 0.1f;
    boolean isFlapping;
    int skinIndex;
    Texture[][] skinFramesArray;
    String[][] skinFramePaths;

    public Bird(float x, float y, float width, float height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        frameIndex = 0;
        velocityY = 0f;
        flapAnimTime = 0f;
        isFlapping = false;
        skinIndex = 0;

        skinFramePaths = new String[][]{
                {
                        "birdTiles/bird0.png",
                        "birdTiles/bird1.png",
                        "birdTiles/bird2.png",
                        "birdTiles/bird1.png",
                },
                {
                        "birdTiles/pose_1_pirat.png",
                        "birdTiles/pose_2_pirat.png",
                        "birdTiles/pose_3_pirat.png",
                        "birdTiles/pose_2_pirat.png",
                }
        };
        flapFrames = new int[]{1, 2, 1, 0};
        skinFramesArray = new Texture[skinFramePaths.length][skinFramePaths[0].length];
        createSkins();
    }

    public void setY(float y) {
        this.y = y;
        velocityY = 0f;
        frameIndex = 0;
        flapAnimTime = 0f;
        isFlapping = false;
    }

    public void onClick() {
        velocityY = flapVelocity;
        flapAnimTime = 0f;
        isFlapping = true;
        frameIndex = flapFrames[0];
    }

    public void fly(float delta) {
        velocityY -= gravity * delta;
        if (velocityY < -maxFallSpeed) {
            velocityY = -maxFallSpeed;
        }
        y += velocityY * delta;

        if (isFlapping) {
            flapAnimTime += delta;
            int animationStep = (int) (flapAnimTime / flapFrameDuration);
            if (animationStep >= flapFrames.length) {
                isFlapping = false;
                frameIndex = 0;
            } else {
                frameIndex = flapFrames[animationStep];
            }
        } else {
            frameIndex = 0;
        }
    }

    public boolean isInField() {
        if (y < 0) return false;
        if (y + height > SCR_HEIGHT) return false;
        return true;
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public float getWidth() {
        return width;
    }

    public float getHeight() {
        return height;
    }

    public void setSkinIndex(int skinIndex) {
        if (skinIndex < 0 || skinIndex >= skinFramesArray.length) {
            return;
        }
        this.skinIndex = skinIndex;
    }

    public void setDifficulty(Difficulty difficulty) {
        gravity = difficulty.birdGravity;
        flapVelocity = difficulty.birdFlapVelocity;
    }

    public void draw(Batch batch) {
        batch.draw(skinFramesArray[skinIndex][frameIndex], x, y, width, height);
    }

    public void dispose() {
        for (Texture[] skinFrames : skinFramesArray) {
            for (Texture texture : skinFrames) {
                texture.dispose();
            }
        }
    }

    void createSkins() {
        for (int skin = 0; skin < skinFramePaths.length; skin++) {
            for (int frame = 0; frame < skinFramePaths[skin].length; frame++) {
                skinFramesArray[skin][frame] = new Texture(skinFramePaths[skin][frame]);
            }
        }
    }
}
