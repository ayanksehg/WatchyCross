package com.watchy.watchycross;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;

import com.watchy.watchycross.R;

public class Water implements IDrawable{
    public  GameView views;
    Bitmap water;
    public Water(Resources resources, GameView view, int X, int Y){
        views = view;

        this.X = X;
        this.Y=Y;
        water = BitmapFactory.decodeResource(resources, R.drawable.watterbetter);
        Width = water.getWidth();
        Height = water.getHeight();
        water = Bitmap.createScaledBitmap(water, 460, 50, true);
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
        canvas.drawBitmap(water, X,Y,null);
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