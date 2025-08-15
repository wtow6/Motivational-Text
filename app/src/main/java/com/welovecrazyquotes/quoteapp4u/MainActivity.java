package com.welovecrazyquotes.quoteapp4u;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    String[] motivationalTexts = {
            "Dima is a penis, and Daywy is a wiki about anatomi.",
            "Code is like humor. When you have to explain it, it’s bad.",
            "Code is the canvas, and you are the artist. Paint your masterpiece",
            "Every line of code is a step towards your dream",
            "Mistakes are proof that you are learning",
            "Your future is written in the language you code",
            "Think big, code smart, dream limitless",
            "Push yourself, because no one else will do it for you"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        TextView textView = findViewById(R.id.motivationText);


        Random random = new Random();
        String randomText = motivationalTexts[random.nextInt(motivationalTexts.length)];

        textView.setText(randomText);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.motivationText), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}