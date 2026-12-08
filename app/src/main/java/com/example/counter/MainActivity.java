package com.example.counter;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;

public class MainActivity extends Activity {
    private int count = 0;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        Button button = new Button(this);
        button.setText("Нажми меня");
        button.setOnClickListener(v -> button.setText("Нажатий: " + ++count));
        setContentView(button);
    }
}
