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

public class VaccineListActivityHepatitis extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vaccine_list_hepatitis);



        Button leerMasBCG = findViewById(R.id.leerMasHepatitisDosis1);
        leerMasBCG.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Al hacer clic en el botón, iniciar la actividad ReadMoreVaccineActivity
                Intent intent = new Intent(VaccineListActivityHepatitis.this, DetailVaccineHepatitis1.class);
                startActivity(intent);
            }
        });


        Button leerMasHepatitis = findViewById(R.id.leerMasHepatitisDosis2);
        leerMasHepatitis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Al hacer clic en el botón, iniciar la actividad ReadMoreVaccineActivity
                Intent intent = new Intent(VaccineListActivityHepatitis.this, DetailVaccineHepatitis2.class);
                startActivity(intent);
            }
        });



        Button leerMasPentavalente = findViewById(R.id.leerMasHepatitisDosis3);
        leerMasPentavalente.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Al hacer clic en el botón, iniciar la actividad ReadMoreVaccineActivity
                Intent intent = new Intent(VaccineListActivityHepatitis.this, DetailVaccineHepatitis3.class);
                startActivity(intent);
            }
        });



    }
}