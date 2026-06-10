package com.watchy.watchycross;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;

import com.watchy.watchycross.R;

public class Log implements IDrawable {
    public int change = 0;
    public GameView views;
    public boolean Reversed = false;
    Bitmap log;
    public Log(Resources resources, GameView view, int X, int Y, int speed, boolean Reversed){
        views = view;
        Speed = speed;
        this.Reversed = Reversed;
        this.X = X;
        this.Y=Y;
        log = BitmapFactory.decodeResource(resources, R.drawable.log);
        Width = log.getWidth();
        Height = log.getHeight();
        log = Bitmap.createScaledBitmap(log, Width/10, Height/20, true);
    }
    public int X;
    public int Speed;
    public int Y;
    public int Width;
    public int Height;
    @Override
    public boolean doesCollide() {
        return false;
    }

    @Override
    public void draw(Canvas canvas) {
        canvas.drawBitmap(log, X,Y,null);
    }

    @Override
    public void update() {
        if (views.tock% views.speed == 0){
            Y++;

        }

        if (views.tock%Speed == 0 && Reversed == false){
            X--;
//still logs, lilypads
        }
        else if (views.tock%Speed == 0 && Reversed ){
            X++;

        }
        if (X<0 && Reversed == false){
            X= 350;
        }
        else if (X>350 && Reversed == true){
            X=0;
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
