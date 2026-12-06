package com.example.namecomposer;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.EditText;
import android.widget.Button;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.widget.Toast;

public class MainActivity extends Activity {

    static {
        System.loadLibrary("native-lib");
    }

    public native String combineNames(String first, String last);

    GradientDrawable shape(int color, int radius) {
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(color);
        bg.setCornerRadius(radius);
        return bg;
    }

    TextView text(String value, int size) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextColor(Color.WHITE);
        t.setTextSize(size);
        t.setGravity(Gravity.CENTER);
        return t;
    }

    EditText input(String hint) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setHintTextColor(Color.LTGRAY);
        e.setTextColor(Color.WHITE);
        e.setTextSize(17);
        e.setSingleLine(true);
        e.setPadding(35, 20, 35, 20);
        e.setBackground(shape(Color.rgb(42, 39, 65), 25));
        return e;
    }

    void addSpace(LinearLayout layout, int height) {
        TextView space = new TextView(this);
        layout.addView(space,
            new LinearLayout.LayoutParams(1, height));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(35, 30, 35, 30);
        root.setBackgroundColor(Color.rgb(15, 14, 30));

        TextView title = text("✨ Name Composer", 27);
        title.setTypeface(null, Typeface.BOLD);

        TextView subtitle = text("Create your beautiful name", 14);

        EditText first = input("Enter your first name");
        EditText last = input("Enter your last name");

        Button combine = new Button(this);
        combine.setText("COMBINE NAMES ✨");
        combine.setTextColor(Color.WHITE);
        combine.setBackground(shape(Color.rgb(125, 55, 220), 35));

        TextView resultTitle = text("YOUR FULL NAME", 14);
        TextView result = text("Your result appears here", 20);
        result.setBackground(shape(Color.rgb(42, 39, 65), 25));
        result.setPadding(20, 25, 20, 25);

        Button copy = new Button(this);
        copy.setText("COPY RESULT");
        copy.setTextColor(Color.WHITE);
        copy.setBackground(shape(Color.rgb(75, 55, 115), 30));

        root.addView(title);
        root.addView(subtitle);
        addSpace(root, 35);
        root.addView(first);
        addSpace(root, 15);
        root.addView(last);
        addSpace(root, 25);
        root.addView(combine);
        addSpace(root, 25);
        root.addView(resultTitle);
        addSpace(root, 10);
        root.addView(result);
        addSpace(root, 15);
        root.addView(copy);

        combine.setOnClickListener(v -> {
            String a = first.getText().toString().trim();
            String b = last.getText().toString().trim();

            if (a.isEmpty() || b.isEmpty()) {
                Toast.makeText(this, "Please enter both names",
                    Toast.LENGTH_SHORT).show();
                return;
            }

            result.setText(combineNames(a, b));
        });

        copy.setOnClickListener(v -> {
            String value = result.getText().toString();

            if (value.equals("Your result appears here")) return;

            ClipboardManager clipboard =
                (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);

            clipboard.setPrimaryClip(
                ClipData.newPlainText("Full Name", value));

            Toast.makeText(this, "Copied!",
                Toast.LENGTH_SHORT).show();
        });

        setContentView(root);
    }
}
