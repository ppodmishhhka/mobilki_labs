package com.example.myapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivityLab4 extends AppCompatActivity implements View.OnClickListener {

    private static final String TAG = "Lab4_Logs";
    private TextView infoTextView;
    private LinearLayout dynamicContainer;
    private int elementCount = 0;

    // Константы для меню
    private final int MENU_ADD = 1, MENU_CLEAR = 2, MENU_EXIT = 3;
    private final int CTX_RED = 4, CTX_GREEN = 5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_lab4);

        infoTextView = findViewById(R.id.infoTextView);
        dynamicContainer = findViewById(R.id.dynamicContainer);
        Button btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> {
            Toast.makeText(this, R.string.toast_back, Toast.LENGTH_SHORT).show();
            finish();
        });

        // инициализация кнопок
        for (int i = 1; i <= 20; i++) {
            String bID = "b" + i;
            int resID = getResources().getIdentifier(bID, "id", getPackageName());
            Button b = findViewById(resID);
            if (b != null) b.setOnClickListener(this);
        }
    }

    // меню
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.add(0, MENU_ADD, 0, R.string.menu_add);
        menu.add(0, MENU_CLEAR, 0, R.string.menu_clear);
        menu.add(0, MENU_EXIT, 0, R.string.menu_exit);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == MENU_ADD) {
            elementCount++;
            TextView tv = new TextView(this);
            tv.setText(getString(R.string.dynamic_element_text) + elementCount);
            tv.setTextSize(20);
            tv.setTextColor(Color.WHITE);
            tv.setPadding(10, 10, 10, 10);

            registerForContextMenu(tv);

            dynamicContainer.addView(tv);
            Toast.makeText(this, R.string.toast_added, Toast.LENGTH_SHORT).show();
            return true;
        } else if (item.getItemId() == MENU_CLEAR) {
            dynamicContainer.removeAllViews();
            elementCount = 0;
            Toast.makeText(this, R.string.toast_cleared, Toast.LENGTH_SHORT).show();
            return true;
        } else if (item.getItemId() == MENU_EXIT) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        // Используем Tag, чтобы запомнить, какой элемент сейчас редактируется
        v.setTag("active");
        menu.setHeaderTitle("Выберите цвет:");
        menu.add(0, CTX_RED, 0, R.string.ctx_color_red);
        menu.add(0, CTX_GREEN, 0, R.string.ctx_color_green);
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        for (int i = 0; i < dynamicContainer.getChildCount(); i++) {
            View v = dynamicContainer.getChildAt(i);
            if ("active".equals(v.getTag())) {
                TextView tv = (TextView) v;
                if (item.getItemId() == CTX_RED) tv.setTextColor(Color.RED);
                if (item.getItemId() == CTX_GREEN) tv.setTextColor(Color.GREEN);
                v.setTag(null);
                break;
            }
        }
        return true;
    }

    @Override
    public void onClick(View v) {
        Button b = (Button) v;
        String levelNum = b.getText().toString();
        infoTextView.setText(getString(R.string.level_prefix) + levelNum);
        Log.d(TAG, "Клик: уровень " + levelNum);
    }
}