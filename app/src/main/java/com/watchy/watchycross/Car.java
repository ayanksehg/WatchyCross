package com.watchy.watchycross;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;

import com.watchy.watchycross.R;

public class Car implements IDrawable {
    public int change = 0;
    public  GameView views;
    public boolean Reversed = false;
    Bitmap car;
    public Car(Resources resources, GameView view, int X, int Y, boolean reversed){
        views = view;
        this.Reversed = reversed;
        this.X = X;
        this.Y=Y;
        if (!Reversed){
            car = BitmapFactory.decodeResource(resources, R.drawable.car);
            Width = car.getWidth();
            Height = car.getHeight();
            car = Bitmap.createScaledBitmap(car, Width/10, Height/10, true);
        }
        else if (Reversed){
            car = BitmapFactory.decodeResource(resources, R.drawable.carreved);
            Width = car.getWidth();
            Height = car.getHeight();
            car = Bitmap.createScaledBitmap(car, Width/16, Height/16, true);
        }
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
        }
        if (views.tock% 3 == 0 && Reversed == false){
            X--;
            if (X<GameView.getMetricWidth()-(GameView.getMetricWidth()+50)){
                X= GameView.getMetricWidth()+50;
            }
        }
        else if (views.tock% 3 == 0 && Reversed == true){
            X++;
            if (X>GameView.getMetricWidth()+50){
                X= GameView.getMetricWidth()-(GameView.getMetricWidth()+50);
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
