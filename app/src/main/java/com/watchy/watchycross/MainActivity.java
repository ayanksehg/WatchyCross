package com.watchy.watchycross;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;


import com.watchy.watchycross.databinding.ActivityMainBinding;

import java.util.Timer;
import java.util.TimerTask;

public class MainActivity extends Activity{
    private Timer timer = new Timer();
    private TextView mTextView;
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        GameView Game = new GameView(this);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(Game);
        Runner Run = new Runner(Game);
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                Run.run();
            }
        }, 0, 1L);
        //setAmbientEnabled();
        //mTextView = binding.text;
    }

    //private void setAmbientEnabled() {
    //}
}