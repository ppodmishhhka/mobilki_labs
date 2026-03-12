package com.example.myapplication;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivityLab3 extends AppCompatActivity implements View.OnClickListener {

    private static final String TAG = "Lab3_Logs";
    private TextView infoTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_lab3);

        infoTextView = findViewById(R.id.infoTextView);
        Button btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> {
            Toast.makeText(this, R.string.toast_back, Toast.LENGTH_SHORT).show();
        });

        // все кнопки
        for (int i = 1; i <= 20; i++) {
            String buttonID = "b" + i;
            int resID = getResources().getIdentifier(buttonID, "id", getPackageName());
            Button b = findViewById(resID);
            if (b != null) {
                b.setOnClickListener(this);
            }
        }
    }

    @Override
    public void onClick(View v) {
        Button b = (Button) v;
        String levelNum = b.getText().toString();

        // динамический текст
        String info = getString(R.string.level_prefix) + levelNum;
        infoTextView.setText(info);

        // логи
        Log.d(TAG, "Клик по кнопке уровня: " + levelNum);
    }
}