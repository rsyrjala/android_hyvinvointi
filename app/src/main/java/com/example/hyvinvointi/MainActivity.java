package com.example.hyvinvointi;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Sovelluksen pääaktiviteetti. Lataa käyttöliittymän
 */
public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }
}
