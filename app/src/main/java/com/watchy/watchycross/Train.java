package com.watchy.watchycross;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;

import com.watchy.watchycross.R;

public class Train implements IDrawable{
    public int change = 0;
    public  GameView views;
    public boolean Reversed = false;
    Bitmap car;
    public Train(Resources resources, GameView view, int X, int Y){
        views = view;

        this.X = X;
        this.Y=Y;

            car = BitmapFactory.decodeResource(resources, R.drawable.train);
            Width = car.getWidth();
            Height = car.getHeight();
            car = Bitmap.createScaledBitmap(car, Width/5, Height/10, true);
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
        canvas.drawBitmap(car, X,Y,null);
    }

    @Override
    public void update() {
        if (views.tock% views.speed == 0){
            Y++;
            //System.out.println(Width);
        }
        if (views.tock% 1 == 0 ) {
            X ++;
            if (X >400) {
                X = -3000;
            }
        }

        if (change > 0){
            if(change%2 == 0) {
                Y--;
            }
            change -= 1;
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
