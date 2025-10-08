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

public class VaccineListNeumococo extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vaccine_list_neumococo);



        Button leerMasNeumococoDosis1 = findViewById(R.id.leerMasNeumococoDosis1);
        leerMasNeumococoDosis1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Al hacer clic en el botón, iniciar la actividad ReadMoreVaccineActivity
                Intent intent = new Intent(VaccineListNeumococo.this, DetailVaccineNeumococo1.class);
                startActivity(intent);
            }
        });


        Button leerMasNeumococoDosis2 = findViewById(R.id.leerMasNeumococoDosis2);
        leerMasNeumococoDosis2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Al hacer clic en el botón, iniciar la actividad ReadMoreVaccineActivity
                Intent intent = new Intent(VaccineListNeumococo.this, DetailVaccineNeumococo2.class);
                startActivity(intent);
            }
        });



        Button leerMasNeumococoDosis3 = findViewById(R.id.leerMasNeumococoDosis3);
        leerMasNeumococoDosis3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Al hacer clic en el botón, iniciar la actividad ReadMoreVaccineActivity
                Intent intent = new Intent(VaccineListNeumococo.this, DetailVaccineNeumococo3.class);
                startActivity(intent);
            }
        });



    }
}