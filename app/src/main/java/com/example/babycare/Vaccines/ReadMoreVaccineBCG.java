package com.example.babycare.Vaccines;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.example.babycare.DetailVaccineBCG;
import com.example.babycare.R;

public class ReadMoreVaccineBCG extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_read_more_vaccine_bcg);

        // Configurar el botón de "Ver Vacuna"
        Button verVacuna = findViewById(R.id.read_more_vaccine_bcg_button);
        verVacuna.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ReadMoreVaccineBCG.this, DetailVaccineBCG.class);
                startActivity(intent);
            }
        });
    }
}
