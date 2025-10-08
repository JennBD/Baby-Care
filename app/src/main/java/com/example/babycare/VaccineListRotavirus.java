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

public class VaccineListRotavirus extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vaccine_list_rotavirus);



        Button leerMasRotavirusDosis1 = findViewById(R.id.leerMasRotavirusDosis1);
        leerMasRotavirusDosis1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Al hacer clic en el botón, iniciar la actividad ReadMoreVaccineActivity
                Intent intent = new Intent(VaccineListRotavirus.this, com.example.babycare.DetailVaccineRotavirus1.class);
                startActivity(intent);
            }
        });


        Button leerMasRotavirusDosis2 = findViewById(R.id.leerMasRotavirusDosis2);
        leerMasRotavirusDosis2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Al hacer clic en el botón, iniciar la actividad ReadMoreVaccineActivity
                Intent intent = new Intent(VaccineListRotavirus.this, com.example.babycare.DetailVaccineRotavirus2.class);
                startActivity(intent);
            }
        });



        Button leerMasRotavirusDosis3 = findViewById(R.id.leerMasRotavirusDosis3);
        leerMasRotavirusDosis3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Al hacer clic en el botón, iniciar la actividad ReadMoreVaccineActivity
                Intent intent = new Intent(VaccineListRotavirus.this, com.example.babycare.DetailVaccineRotavirus3.class);
                startActivity(intent);
            }
        });



    }
}