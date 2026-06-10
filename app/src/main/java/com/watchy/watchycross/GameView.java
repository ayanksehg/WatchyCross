package com.watchy.watchycross;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.widget.ScrollView;


import androidx.core.view.InputDeviceCompat;
import androidx.core.view.MotionEventCompat;

import java.util.ArrayList;

public class GameView extends ScrollView {
    public Grass ground;
    public Water waters;
    public String Thisisarandomvariable = "I added this cuz I was confuzzeled";
    public Chicken player;
    public Car car;
    public Log log;
    public Log lot;
    public boolean dead = false;
    public int tock = 0;
    public int speed = 25;
    public boolean rev = false;
    public double getSpeed = 0;
    public Paint red = new Paint();
    public Paint white = new Paint();
    public Train train;
    public Grass Lagfix;
    public int score = -5;
    public boolean riverev = false;
    public static Activity mainact;

    ArrayList <IDrawable> Grasses = new ArrayList<IDrawable>();
    ArrayList <IDrawable> Cars = new ArrayList<IDrawable>();
    ArrayList <IDrawable> Logs = new ArrayList<IDrawable>();
    ArrayList <IDrawable> Trains = new ArrayList<IDrawable>();
    @Override
    protected void onDraw(Canvas canvas) {

        super.onDraw(canvas);
        if (dead == false) {


            for (int x = 0; x < Grasses.size(); x++) {
                Grasses.get(x).draw(canvas);
            }
            for (int x = 0; x < Cars.size(); x++) {
                Cars.get(x).draw(canvas);


            }
            for (int x = 0; x < Logs.size(); x++) {
                Logs.get(x).draw(canvas);
            }
            for (int x = 0; x < Trains.size(); x++) {
                Trains.get(x).draw(canvas);
            }

            player.draw(canvas);
            canvas.drawText(""+score, 100,50, white);
        }
        else{

            canvas.drawText("You Died! Tap to Restart", 100,100, red);
            canvas.drawText("Score: " + score, 100,150, red);


        }
    }

    public GameView(Context context) {
        super(context);
        red.setColor(Color.RED);
        red.setStyle(Paint.Style.FILL);    
        red.setTextSize(18);
        white.setColor(Color.WHITE);
        white.setStyle(Paint.Style.FILL);
        white.setTextSize(24);
        mainact = (Activity)context;
        int y = -50;
        player = new Chicken(getResources(), this);

        for(int x =0; x<18; x++){

            Grasses.add(new Grass(getResources(), this, 0, y));

            y+=50;
        }
        this.setFocusable(true);
        this.requestFocus();


    }

    public void setDead(){
        dead = true;

    }
    public void tick(double deltatime){
        this.requestFocus();
        //System.out.println(getMetricWidth());
        int random = (int)(Math.random()*10);
        int rando = (int)(Math.random()*100);
        int rand = (int)(Math.random())+1;
        int revdom = (int)(Math.random()*2);
        int trandom = (int)(Math.random()*-3000);

        if (dead == false&&Grasses.get(Grasses.size()-1).getY()>-50 && Grasses.get(Grasses.size()-1).getY()%50 ==0 ){
            if (random == 0|| random == 4 || random == 7){
                Lagfix = new Grass(getResources(), this, 0, -50);
                Grasses.add(Lagfix);
            }
            else if (random == 1 || random == 5 || random == 8){
                riverev =! riverev;
                if(rand < 2){ //getSpeed != 0 && Math.abs(getSpeed-rand) <= 2
                    rand=3;


                }
                Grasses.add(new Water(getResources(), this, 0, -50));
                log = new Log(getResources(), this, rando, -45, rand, riverev);
                Logs.add(log);
                rando+=(100+rando/random);
                lot = new Log(getResources(), this, rando, -45, rand, riverev);
                Logs.add(lot);
                getSpeed= rand;
            }
            else if (random == 2 || random == 6 || random == 9){
                if (revdom==0){
                    rev=true;
                }
                else{
                    rev=false;
                }
                Grasses.add(new Road(getResources(), this, 0, -50));
                car = new Car(getResources(), this, rando, -45, rev);
                Cars.add(car);
            }
            else if (random == 3){
                Tracks newtrack= new Tracks(getResources(), this, 0, -50);
                Grasses.add(newtrack);
                train = new Train(getResources(), this, trandom, -45);
                Trains.add(train);
                newtrack.usetrain(train);
            }
        }
        player.update();
        //car.update();
        boolean attached = false;
        for(int x= 0; x<Logs.size(); x++) {
            Logs.get(x).update();
            if (player.collision(Logs.get(x).getX(), Logs.get(x).getY()) == true) {

                player.X = Logs.get(x).getX();
                attached = true;
            }
        }
        for(int x= 0; x<Grasses.size(); x++){
            Grasses.get(x).update();
            if(Grasses.get(x).getY() >= getMetricHeight()+50){
                Grasses.remove(x);
                continue;
            }
            if(Grasses.size()>0 && player.collision(Grasses.get(x).getY()) == true){
                if(Grasses.get(x) instanceof Water && attached == false && player.change ==0){
                    setDead();
                    break;
                }
            }
        }
        for(int x= 0; x<Cars.size(); x++){
            Cars.get(x).update();
            if(Cars.size()>0 && player.collision(Cars.get(x).getX(), Cars.get(x).getY()) == true){

                setDead();
                break;
            }
        }
        for(int x= 0; x<Trains.size(); x++){
            Trains.get(x).update();
            if(Trains.size()>0 && player.traincollision(Trains.get(x).getX(), Trains.get(x).getY()) == true){

                setDead();
                break;
            }
        }
        if(player.Y<=125){
            speed=1;
        }
        if (player.Y>= getMetricHeight()-20){
            setDead();
        }
        else if(dead == false && player.Y>100){
            speed =25;
        }
        tock++;
        //ground.update();
        super.invalidate();

    }


    @Override
    public boolean onGenericMotionEvent(MotionEvent event) {

        if (event.getAction() == MotionEvent.ACTION_SCROLL &&
                event.isFromSource(InputDeviceCompat.SOURCE_ROTARY_ENCODER)
        ) {
            float delta = event.getAxisValue(MotionEventCompat.AXIS_SCROLL);

            if(delta < 0 && player.change==0){
                player.X += 5;

            }
            else if(delta > 0 && player.change==0){
                player.X -= 5;
            }
            if(player.X>getMetricWidth()-54){
                player.X = getMetricWidth()-54;
            }
            else if(player.X<15){
                player.X=15;
            }

        }
        return true;
    }


    @Override
    public boolean onTouchEvent(MotionEvent event){
        if (dead){
            speed=25;
            player = new Chicken(getResources(), this);
            Logs.clear();
            Cars.clear();
            Grasses.clear();
            Trains.clear();
            score = -5;
            int y =-50;
            for(int x =0; x<10; x++){

                Grasses.add(new Grass(getResources(), this, 0, y));
                y+=50;
            }
            dead=false;
            return super.onTouchEvent(event);
        }
        if(event.getAction() == MotionEvent.ACTION_DOWN && player.change==0 ){
            if(event.getY() >getMetricHeight()-100){
                player.backwards = true;
                player.change = 100;
                score-=1;
            }
            else if(event.getX() > getMetricWidth()-74){
                player.X+=25;
                if(player.X>getMetricWidth()-54){
                    player.X = getMetricWidth()-54;
                }
            }
            else if(event.getX() < 70){
                player.X-=25;
                if(player.X<15){
                    player.X=15;
                }
            }
            else {
                player.backwards = false;
                player.change = 100;
                score+=1;
            }

        }

        return super.onTouchEvent(event);
    }
    public static int getMetricHeight(){
       return mainact.getWindowManager().getCurrentWindowMetrics().getBounds().height();

    }
    public static int getMetricWidth(){
        return mainact.getWindowManager().getCurrentWindowMetrics().getBounds().width();
    }
}
