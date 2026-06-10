package com.watchy.watchycross;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;

import com.watchy.watchycross.R;

public class Tracks implements IDrawable{
    public  GameView views;
    Bitmap road;
    Bitmap redroad;
    public Tracks(Resources resources, GameView view, int X, int Y){
        views = view;

        this.X = X;
        this.Y=Y;
        road = BitmapFactory.decodeResource(resources, R.drawable.tracks);
        Width = road.getWidth();
        Height = road.getHeight();
        road = Bitmap.createScaledBitmap(road, 460, 50, true);
        redroad = BitmapFactory.decodeResource(resources, R.drawable.tredacks);
        Width = redroad.getWidth();
        Height = redroad.getHeight();
        redroad = Bitmap.createScaledBitmap(redroad, 460, 50, true);
    }
    public int X;
    public int Y;
    public int Width;
    public int Height;
    public Train mytrain;
    @Override
    public boolean doesCollide() {
        return false;
    }

    @Override
    public void draw(Canvas canvas) {
        Paint REDPAINT = new Paint();
        REDPAINT.setColor(Color.RED);
        if(mytrain!=null &&  mytrain.X >= -750){
            canvas.drawBitmap(redroad, X,Y,null);
        }
        else{
            canvas.drawBitmap(road, X,Y,null);
        }


    }

    @Override
    public void update() {
        if (views.tock% views.speed == 0){
            Y++;
        }
    }
    public void usetrain(Train train){

        mytrain=train;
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
