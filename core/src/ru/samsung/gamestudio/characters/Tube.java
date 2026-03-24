package ru.samsung.gamestudio.characters;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;
import static ru.samsung.gamestudio.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

import java.util.Random;
import ru.samsung.gamestudio.Difficulty;

public class Tube {

    Texture textureUpperTube;
    Texture textureDownTube;

    Random random;

    float x, gapY;
    int distanceBetweenTubes;

    boolean isPointReceived;

    float speed = 420f;
    final int width = 200;
    final int height = 700;
    int gapHeight = 400;
    int padding = 40;
    int tubeIdx;
    int tubeCount;

    public Tube(int tubeCount, int tubeIdx) {
        random = new Random();
        this.tubeCount = tubeCount;
        this.tubeIdx = tubeIdx;
        distanceBetweenTubes = (SCR_WIDTH + width) / (tubeCount - 1);
        reset(tubeIdx);

        textureUpperTube = new Texture("tubes/tube_flipped.png");
        textureDownTube = new Texture("tubes/tube.png");
    }

    public void draw(Batch batch) {
        batch.draw(textureUpperTube, x, gapY + gapHeight / 2, width, height);
        batch.draw(textureDownTube, x, gapY - gapHeight / 2 - height, width, height);
    }

    public void move(float delta) {
        x -= speed * delta;
        if (x < -width) {
            isPointReceived = false;
            x = SCR_WIDTH + distanceBetweenTubes;
            randomizeGap();
        }
    }

    public boolean isHit(Bird bird) {
        if (bird.getY() <= gapY - gapHeight / 2 && bird.getX() + bird.getWidth() >= x && bird.getX() <= x + width)
            return true;
        if (bird.getY() + bird.getHeight() >= gapY + gapHeight / 2 && bird.getX() + bird.getWidth() >= x && bird.getX() <= x + width)
            return true;

        return false;
    }

    public boolean needAddPoint(Bird bird) {
        return !isPointReceived && bird.getX() > x + width;
    }

    public void setPointReceived() {
        isPointReceived = true;
    }

    public void reset(int tubeIdx) {
        this.tubeIdx = tubeIdx;
        x = distanceBetweenTubes * tubeIdx + SCR_WIDTH;
        isPointReceived = false;
        randomizeGap();
    }

    public void setDifficulty(Difficulty difficulty) {
        speed = difficulty.tubeSpeed;
        gapHeight = difficulty.tubeGapHeight;
        padding = difficulty.tubePadding;
    }

    void randomizeGap() {
        gapY = gapHeight / 2f + padding + random.nextInt(SCR_HEIGHT - 2 * (padding + gapHeight / 2));
    }

    public void dispose() {
        textureDownTube.dispose();
        textureUpperTube.dispose();
    }
}
