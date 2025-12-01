package com.example.awsomenotes;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class NoteActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note);

        Button ruturnButton = findViewById(R.id.returnButton);
        ruturnButton.setOnClickListener(v -> {
            Intent intent = new Intent(NoteActivity.this, MainActivity.class);
            startActivity(intent);
        });
    }
}
