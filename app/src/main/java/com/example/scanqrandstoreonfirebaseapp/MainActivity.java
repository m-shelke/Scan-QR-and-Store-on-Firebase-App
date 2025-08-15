package com.example.scanqrandstoreonfirebaseapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.scanqrandstoreonfirebaseapp.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    //initiating ViewBinding
    ActivityMainBinding binding;

    //XML views
   public static TextView scannerResultTv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        //inflating Views
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        //Attaching Views
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        scannerResultTv = findViewById(R.id.scannDataTV);

        //click listener
        binding.scannerBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                //jumped new Activity and don't finish it here
                startActivity(new Intent(MainActivity.this, ScannerActivity.class));
            }
        });


    }
}