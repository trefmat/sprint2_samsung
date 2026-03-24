package ru.samsung.gamestudio;

public enum Difficulty {
    EASY(340f, 460, 70, 1600f, 740f),
    NORMAL(420f, 400, 40, 1800f, 700f),
    HARD(520f, 330, 20, 2100f, 680f);

    public final float tubeSpeed;
    public final int tubeGapHeight;
    public final int tubePadding;
    public final float birdGravity;
    public final float birdFlapVelocity;

    Difficulty(float tubeSpeed, int tubeGapHeight, int tubePadding, float birdGravity, float birdFlapVelocity) {
        this.tubeSpeed = tubeSpeed;
        this.tubeGapHeight = tubeGapHeight;
        this.tubePadding = tubePadding;
        this.birdGravity = birdGravity;
        this.birdFlapVelocity = birdFlapVelocity;
    }
}
