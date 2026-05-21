package com.example.practica19mobile;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextView textDateTime;
    private Calendar currentDateTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        textDateTime = findViewById(R.id.textDateTime);
        Button buttonDate = findViewById(R.id.buttonDate);
        Button buttonTime = findViewById(R.id.buttonTime);
        Button buttonNextScreen = findViewById(R.id.buttonNextScreen);

        currentDateTime = Calendar.getInstance();
        updateDateTimeDisplay();

        buttonDate.setOnClickListener(v -> {
            DatePickerDialog dateDialog = new DatePickerDialog(MainActivity.this,
                    (view, year, month, dayOfMonth) -> {
                        currentDateTime.set(Calendar.YEAR, year);
                        currentDateTime.set(Calendar.MONTH, month);
                        currentDateTime.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                        updateDateTimeDisplay();
                    },
                    currentDateTime.get(Calendar.YEAR),
                    currentDateTime.get(Calendar.MONTH),
                    currentDateTime.get(Calendar.DAY_OF_MONTH));
            dateDialog.show();
        });

        buttonTime.setOnClickListener(v -> {
            TimePickerDialog timeDialog = new TimePickerDialog(MainActivity.this,
                    (view, hourOfDay, minute) -> {
                        currentDateTime.set(Calendar.HOUR_OF_DAY, hourOfDay);
                        currentDateTime.set(Calendar.MINUTE, minute);
                        updateDateTimeDisplay();
                    },
                    currentDateTime.get(Calendar.HOUR_OF_DAY),
                    currentDateTime.get(Calendar.MINUTE),
                    true);
            timeDialog.show();
        });

        buttonNextScreen.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            startActivity(intent);
        });
    }

    private void updateDateTimeDisplay() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault());
        textDateTime.setText(sdf.format(currentDateTime.getTime()));
    }
}