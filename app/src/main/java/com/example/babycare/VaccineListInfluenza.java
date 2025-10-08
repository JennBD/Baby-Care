package com.example.babycare;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.example.babycare.DetailVaccineHepatitis1;
import com.example.babycare.DetailVaccineHepatitis2;
import com.example.babycare.DetailVaccineHepatitis3;
import com.example.babycare.Vaccines.ReadMoreVaccineBCG;

public class VaccineListInfluenza extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vaccine_list_influenza);



        Button leerMasInfluenzaDosis1 = findViewById(R.id.leerMasInfluenzaDosis1);
        leerMasInfluenzaDosis1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Al hacer clic en el botón, iniciar la actividad ReadMoreVaccineActivity
                Intent intent = new Intent(VaccineListInfluenza.this, DetailVaccineInfluenza1.class);
                startActivity(intent);
            }
        });


        Button leerMasInfluenzaDosis2 = findViewById(R.id.leerMasInfluenzaDosis2);
        leerMasInfluenzaDosis2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Al hacer clic en el botón, iniciar la actividad ReadMoreVaccineActivity
                Intent intent = new Intent(VaccineListInfluenza.this, DetailVaccineInfluenza2.class);
                startActivity(intent);
            }
        });





    }
}