package com.example.babycare;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.example.babycare.Vaccines.ReadMoreVaccineBCG;

public class VaccineListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vaccine_list);

        Button leerMasBCG = findViewById(R.id.leerMasBCG);
        leerMasBCG.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Al hacer clic en el botón, iniciar la actividad ReadMoreVaccineActivity
                Intent intent = new Intent(VaccineListActivity.this, com.example.babycare.DetailVaccineBCG.class);
                startActivity(intent);
            }
        });


        Button leerMasHepatitis = findViewById(R.id.leerMasHepatitis);
        leerMasHepatitis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Al hacer clic en el botón, iniciar la actividad ReadMoreVaccineActivity
                Intent intent = new Intent(VaccineListActivity.this, VaccineListActivityHepatitis.class);
                startActivity(intent);
            }
        });



        Button leerMasPentavalente = findViewById(R.id.leerMasPentavalente);
        leerMasPentavalente.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Al hacer clic en el botón, iniciar la actividad ReadMoreVaccineActivity
                Intent intent = new Intent(VaccineListActivity.this, VaccineListPentavalente.class);
                startActivity(intent);
            }
        });


        Button leerMasRotavirus = findViewById(R.id.leerMasRotavirus);
        leerMasRotavirus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Al hacer clic en el botón, iniciar la actividad ReadMoreVaccineActivity
                Intent intent = new Intent(VaccineListActivity.this, VaccineListRotavirus.class);
                startActivity(intent);
            }
        });



        Button leerMasNeumococo = findViewById(R.id.leerMasNeumococo);
        leerMasNeumococo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Al hacer clic en el botón, iniciar la actividad ReadMoreVaccineActivity
                Intent intent = new Intent(VaccineListActivity.this, VaccineListNeumococo.class);
                startActivity(intent);
            }
        });


        Button leerMasInfluenza = findViewById(R.id.leerMasInfluenza);
        leerMasInfluenza.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Al hacer clic en el botón, iniciar la actividad ReadMoreVaccineActivity
                Intent intent = new Intent(VaccineListActivity.this, VaccineListInfluenza.class);
                startActivity(intent);
            }
        });
    }
}