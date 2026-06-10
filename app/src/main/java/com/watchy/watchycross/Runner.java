package com.watchy.watchycross;

public class Runner implements Runnable{
    private GameView Game;
    @Override
    public void run() {
        Game.tick(60);
    }
    public Runner(GameView game){
        Game = game;
    }
}
