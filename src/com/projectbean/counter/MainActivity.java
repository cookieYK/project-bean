package com.projectbean.counter;

import android.app.Activity;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private static final String KEY_COUNT = "count";

    private int count;
    private TextView number;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        // Restores the number after a screen rotation.
        if (state != null) count = state.getInt(KEY_COUNT);
        int bean = getResources().getColor(R.color.bean);

        number = new TextView(this);
        number.setId(R.id.number);
        number.setTextSize(96);
        number.setTextColor(bean);
        number.setGravity(Gravity.CENTER);

        Button button = new Button(this);
        button.setId(R.id.button);
        button.setText(R.string.tap);
        button.setTextSize(24);
        button.setTextColor(Color.WHITE);
        button.setBackgroundTintList(ColorStateList.valueOf(bean));
        int pad = (int) (24 * getResources().getDisplayMetrics().density);
        button.setPadding(pad * 2, pad, pad * 2, pad);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                count++;
                showCount();
            }
        });

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams wrap = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        layout.addView(number, wrap);
        layout.addView(button, new LinearLayout.LayoutParams(wrap));
        setContentView(layout);
        showCount();
    }

    private void showCount() {
        number.setText(String.valueOf(count));
    }

    @Override
    protected void onSaveInstanceState(Bundle out) {
        super.onSaveInstanceState(out);
        out.putInt(KEY_COUNT, count);
    }
}
