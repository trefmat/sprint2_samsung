package ru.samsung.gamestudio.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import ru.samsung.gamestudio.Difficulty;
import ru.samsung.gamestudio.components.MovingBackground;
import ru.samsung.gamestudio.MyGdxGame;
import ru.samsung.gamestudio.components.TextButton;

public class ScreenMenu implements Screen {

    MyGdxGame myGdxGame;

    MovingBackground background;
    TextButton buttonStart;
    TextButton buttonExit;
    TextButton buttonSkin;
    TextButton buttonDifficulty;
    BitmapFont infoFont;
    Texture[] skinPreviews;

    public ScreenMenu(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;

        buttonStart = new TextButton(100, 400, "Start");
        buttonExit = new TextButton(700, 400, "Exit");
        buttonDifficulty = new TextButton(100, 170, "Difficulty");
        buttonSkin = new TextButton(700, 170, "Skin");
        infoFont = new BitmapFont();
        infoFont.getData().setScale(2.2f);
        infoFont.setColor(Color.WHITE);
        skinPreviews = new Texture[]{
                new Texture("birdTiles/bird1.png"),
                new Texture("birdTiles/pose_2_pirat.png")
        };
        background = new MovingBackground("backgrounds/restart_bg.png");
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        if (Gdx.input.justTouched()) {

            Vector3 touch = myGdxGame.camera.unproject(
                    new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0)
            );

            if (buttonStart.isHit((int) touch.x, (int) touch.y)) {
                myGdxGame.setScreen(myGdxGame.screenGame);
            }
            if (buttonExit.isHit((int) touch.x, (int) touch.y)) {
                Gdx.app.exit();
            }
            if (buttonSkin.isHit((int) touch.x, (int) touch.y)) {
                int skinsCount = myGdxGame.getBirdSkinsCount();
                int current = myGdxGame.getSelectedBirdSkinIndex();
                int next = (current + 1) % skinsCount;
                int attempts = 0;
                while (attempts < skinsCount && !myGdxGame.isBirdSkinUnlocked(next)) {
                    next = (next + 1) % skinsCount;
                    attempts++;
                }
                if (myGdxGame.isBirdSkinUnlocked(next)) {
                    myGdxGame.setSelectedBirdSkinIndex(next);
                }
            }
            if (buttonDifficulty.isHit((int) touch.x, (int) touch.y)) {
                Difficulty[] all = Difficulty.values();
                int next = (myGdxGame.getSelectedDifficulty().ordinal() + 1) % all.length;
                myGdxGame.setSelectedDifficulty(all[next]);
            }
        }

        ScreenUtils.clear(1, 0, 0, 1);
        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);
        myGdxGame.batch.begin();

        background.draw(myGdxGame.batch);
        buttonStart.draw(myGdxGame.batch);
        buttonExit.draw(myGdxGame.batch);
        buttonSkin.draw(myGdxGame.batch);
        buttonDifficulty.draw(myGdxGame.batch);
        Difficulty difficulty = myGdxGame.getSelectedDifficulty();
        infoFont.draw(myGdxGame.batch, "Best (" + difficulty.name() + "): " + myGdxGame.getBestScore(), 70, 690);
        infoFont.draw(myGdxGame.batch, "Difficulty: " + difficulty.name(), 120, 140);
        int selectedBirdSkin = myGdxGame.getSelectedBirdSkinIndex();
        myGdxGame.batch.draw(skinPreviews[selectedBirdSkin], 860, 20, 140, 112);
        String nextSkinUnlockInfo = "Skins: all unlocked";
        for (int i = 0; i < myGdxGame.getBirdSkinsCount(); i++) {
            if (!myGdxGame.isBirdSkinUnlocked(i)) {
                nextSkinUnlockInfo = "Next skin unlock at best: " + myGdxGame.getBirdSkinUnlockScore(i);
                break;
            }
        }
        infoFont.draw(myGdxGame.batch, nextSkinUnlockInfo, 700, 140);

        myGdxGame.batch.end();
    }

    @Override
    public void resize(int width, int height) {

    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {
        background.dispose();
        buttonExit.dispose();
        buttonStart.dispose();
        buttonSkin.dispose();
        buttonDifficulty.dispose();
        infoFont.dispose();
        for (Texture skinPreview : skinPreviews) {
            skinPreview.dispose();
        }
    }
}
