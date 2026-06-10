package com.watchy.watchycross;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;

import com.watchy.watchycross.R;

public class Chicken implements IDrawable {

    public int change = 0;
    public  GameView views;
    Bitmap chicken;

    public Chicken(Resources resources, GameView view){
        views = view;

        X = (GameView.getMetricWidth()-48)/2;
        Y=239;
        chicken = BitmapFactory.decodeResource(resources, R.drawable.chicken);
        Width = chicken.getWidth();
        Height = chicken.getHeight();
        chicken = Bitmap.createScaledBitmap(chicken, Width/16, Height/16, true);
    }
    public int X;
    public int Y;
    public int Width;
    public int Height;
    public boolean backwards = false;


    @Override
    public boolean doesCollide() {
        return false;
    }

    @Override
    public void draw(Canvas canvas) {
        canvas.drawBitmap(chicken, X,Y,null);
    }

    @Override
    public void update() {
        if (views.tock% views.speed == 0){
            Y++;

        }

        if (backwards == false && change > 0){
            if(change%2 == 0) {
                Y--;

            }
            change -= 1;
        }
        else if (backwards == true && change > 0){
            if(change%2 == 0) {
                Y++;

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
    public boolean collision(int x, int y){
        if(Math.abs(X - x)<= 54 && Math.abs(Y - y)<= 30){
            return true;
        }
        else{
            return false;
        }
    }
    public boolean traincollision(int x, int y){
        if(Math.abs(X - x-217)<= 150 && Math.abs(Y - y)<= 30){
            //System.out.println("Distnace" + Math.abs(X - x-109) );
            return true;
        }
        else{
            return false;
        }
    }
    public boolean collision(int y){
        if (Math.abs(Y - y)<= 30){
            return true;
        }
        else{
            return false;
        }
    }
}
