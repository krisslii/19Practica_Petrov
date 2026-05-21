package com.example.practica19mobile;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity implements CustomDialogFragment.NoticeDialogListener {

    private TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        textResult = findViewById(R.id.textResult);
        Button buttonCustomDialog = findViewById(R.id.buttonCustomDialog);

        buttonCustomDialog.setOnClickListener(v -> {
            CustomDialogFragment dialog = new CustomDialogFragment();
            Bundle args = new Bundle();
            args.putString("initial_text", textResult.getText().toString());
            dialog.setArguments(args);
            dialog.show(getSupportFragmentManager(), "CustomDialog");
        });
    }

    @Override
    public void onDialogPositiveClick(String inputText) {
        textResult.setText(inputText);
    }
}