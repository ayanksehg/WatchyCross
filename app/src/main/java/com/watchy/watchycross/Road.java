package com.watchy.watchycross;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;

import com.watchy.watchycross.R;

public class Road implements IDrawable{
    public  GameView views;
    Bitmap road;
    public Road(Resources resources, GameView view, int X, int Y){
        views = view;

        this.X = X;
        this.Y=Y;
        road = BitmapFactory.decodeResource(resources, R.drawable.road);
        Width = road.getWidth();
        Height = road.getHeight();
        road = Bitmap.createScaledBitmap(road, 460, 50, true);
    }
    public int X;
    public int Y;
    public int Width;
    public int Height;

    @Override
    public boolean doesCollide() {
        return false;
    }

    @Override
    public void draw(Canvas canvas) {
        canvas.drawBitmap(road, X,Y,null);
    }

    @Override
    public void update() {
        if (views.tock% views.speed == 0){
            Y++;
        }
    }

    @Override
    public int getY() {
        return Y;
    }
    @Override
    public int getX() {
        return X;
    }
}
