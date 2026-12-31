package com.example.homework2_291226;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button btnClickme;
    int counter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        btnClickme=(Button) findViewById(R.id.Btn_clickme);

        counter = 0;

    }

    public void click(View view) {
        counter++;
        //if (counter == 1)
           // btnClickme.setText(String.valueOf("Oh, yea, I've been clicked!"));
        btnClickme.setText(String.valueOf("Click me"));
        btnClickme.setText(String.valueOf(counter));
        if (counter == 6){
            btnClickme.setText(String.valueOf("Enough to click. Go to new start!"));
            counter = 0;}


    }
}