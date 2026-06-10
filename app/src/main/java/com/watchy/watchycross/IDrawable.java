package com.watchy.watchycross;

import android.graphics.Canvas;

public interface IDrawable {
    int X = 0;
    int Y = 0;
    int Width = 0;
    int Height = 0;

    boolean doesCollide();
    void draw(Canvas canvas);
    void update();
    int getY();
    int getX();
}
