package ru.samsung.gamestudio;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import ru.samsung.gamestudio.screens.ScreenGame;
import ru.samsung.gamestudio.screens.ScreenMenu;
import ru.samsung.gamestudio.screens.ScreenRestart;

public class MyGdxGame extends Game {

    public SpriteBatch batch;
    public OrthographicCamera camera;

    public static final int SCR_WIDTH = 1280;
    public static final int SCR_HEIGHT = 720;
    public static final int[] BIRD_SKIN_UNLOCK_SCORES = {0, 0};

    public ScreenGame screenGame;
    public ScreenMenu screenMenu;
    public ScreenRestart screenRestart;
    Preferences preferences;
    int bestScoreOverall;
    int selectedBirdSkinIndex;
    Difficulty selectedDifficulty;

    @Override
    public void create() {
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        camera.setToOrtho(false, SCR_WIDTH, SCR_HEIGHT);
        preferences = Gdx.app.getPreferences("flappy_bird_data");
        int legacyBestScore = preferences.getInteger("best_score", 0);
        bestScoreOverall = preferences.getInteger("best_score_overall", legacyBestScore);
        if (!preferences.contains(getDifficultyBestKey(Difficulty.NORMAL))) {
            preferences.putInteger(getDifficultyBestKey(Difficulty.NORMAL), legacyBestScore);
            preferences.flush();
        }
        selectedBirdSkinIndex = preferences.getInteger("selected_bird_skin_index", 0);
        selectedDifficulty = readDifficulty(preferences.getString("selected_difficulty", Difficulty.NORMAL.name()));
        if (!isBirdSkinUnlocked(selectedBirdSkinIndex)) {
            selectedBirdSkinIndex = 0;
            preferences.putInteger("selected_bird_skin_index", 0);
            preferences.flush();
        }

        screenGame = new ScreenGame(this);
        screenMenu = new ScreenMenu(this);
        screenRestart = new ScreenRestart(this);

        setScreen(screenMenu);
    }

    public int getBestScore() {
        return preferences.getInteger(getDifficultyBestKey(selectedDifficulty), 0);
    }

    public void updateBestScore(int score) {
        int currentDifficultyBest = getBestScore();
        if (score > currentDifficultyBest) {
            preferences.putInteger(getDifficultyBestKey(selectedDifficulty), score);
        }
        if (score > bestScoreOverall) {
            bestScoreOverall = score;
            preferences.putInteger("best_score_overall", bestScoreOverall);
            preferences.putInteger("best_score", bestScoreOverall);
        }
        if (score > currentDifficultyBest || score > bestScoreOverall) {
            preferences.flush();
        }
    }

    public int getBirdSkinsCount() {
        return BIRD_SKIN_UNLOCK_SCORES.length;
    }

    public boolean isBirdSkinUnlocked(int birdSkinIndex) {
        if (birdSkinIndex < 0 || birdSkinIndex >= BIRD_SKIN_UNLOCK_SCORES.length) {
            return false;
        }
        return bestScoreOverall >= BIRD_SKIN_UNLOCK_SCORES[birdSkinIndex];
    }

    public int getBirdSkinUnlockScore(int birdSkinIndex) {
        if (birdSkinIndex < 0 || birdSkinIndex >= BIRD_SKIN_UNLOCK_SCORES.length) {
            return Integer.MAX_VALUE;
        }
        return BIRD_SKIN_UNLOCK_SCORES[birdSkinIndex];
    }

    public int getSelectedBirdSkinIndex() {
        if (!isBirdSkinUnlocked(selectedBirdSkinIndex)) {
            selectedBirdSkinIndex = 0;
        }
        return selectedBirdSkinIndex;
    }

    public void setSelectedBirdSkinIndex(int birdSkinIndex) {
        if (!isBirdSkinUnlocked(birdSkinIndex)) {
            return;
        }
        selectedBirdSkinIndex = birdSkinIndex;
        preferences.putInteger("selected_bird_skin_index", selectedBirdSkinIndex);
        preferences.flush();
    }

    public Difficulty getSelectedDifficulty() {
        return selectedDifficulty;
    }

    public void setSelectedDifficulty(Difficulty difficulty) {
        selectedDifficulty = difficulty;
        preferences.putString("selected_difficulty", difficulty.name());
        preferences.flush();
    }

    String getDifficultyBestKey(Difficulty difficulty) {
        return "best_score_" + difficulty.name().toLowerCase();
    }

    Difficulty readDifficulty(String value) {
        for (Difficulty difficulty : Difficulty.values()) {
            if (difficulty.name().equalsIgnoreCase(value)) {
                return difficulty;
            }
        }
        return Difficulty.NORMAL;
    }


    @Override
    public void dispose() {
        if (screenMenu != null) {
            screenMenu.dispose();
        }
        if (screenGame != null) {
            screenGame.dispose();
        }
        if (screenRestart != null) {
            screenRestart.dispose();
        }
        batch.dispose();
    }
}
