package com.example.project;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText ename, eage;
    Button bsave,bretrive,bclear;
    TextView tname,tage;

    public static final String PREF_NAME = "MyPrefs";
    public static final String KEY_NAME = "name";
    public static final String KEY_AGE = "age";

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
        ename = findViewById(R.id.ename);
        eage = findViewById(R.id.eage);

        bsave = findViewById(R.id.bsave);
        bretrive = findViewById(R.id.bretrive);
        bclear = findViewById(R.id.bclear);
        tname = findViewById(R.id.tname);
        tage = findViewById(R.id.tage);

        // SAVE DATA
        bsave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                SharedPreferences sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();

                editor.putString("name", ename.getText().toString());
                editor.putString("age", eage.getText().toString());

                editor.apply();

                Toast.makeText(MainActivity.this, "Data Saved", Toast.LENGTH_SHORT).show();
            }
        });

        // RETRIEVE DATA
        bretrive.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                SharedPreferences sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);


                String name = sharedPreferences.getString(KEY_NAME, "");
                String age = sharedPreferences.getString(KEY_AGE, "");


                tname.setText(name);
                tage.setText(age);

                Toast.makeText(MainActivity.this, "Data Retrieved", Toast.LENGTH_SHORT).show();
            }
        });

        // CLEAR DATA
        bclear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                SharedPreferences sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();

                editor.clear();
                editor.apply();

                ename.setText(sharedPreferences.getString(KEY_NAME, ""));
                eage.setText(sharedPreferences.getString(KEY_AGE, ""));
                tname.setText("");
                tage.setText("");

                Toast.makeText(MainActivity.this, "Data Cleared", Toast.LENGTH_SHORT).show();
            }

        });
    }
}