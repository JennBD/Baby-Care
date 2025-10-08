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

public class VaccineListPentavalente extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vaccine_list_pentavalente);



        Button leerMasPentavalenteDosis1 = findViewById(R.id.leerMasPentavalenteDosis1);
        leerMasPentavalenteDosis1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Al hacer clic en el botón, iniciar la actividad ReadMoreVaccineActivity
                Intent intent = new Intent(VaccineListPentavalente.this, com.example.babycare.DetailVaccinePentavalente1.class);
                startActivity(intent);
            }
        });


        Button leerMasPentavalenteDosis2 = findViewById(R.id.leerMasPentavalenteDosis2);
        leerMasPentavalenteDosis2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Al hacer clic en el botón, iniciar la actividad ReadMoreVaccineActivity
                Intent intent = new Intent(VaccineListPentavalente.this, com.example.babycare.DetailVaccinePentavalente2.class);
                startActivity(intent);
            }
        });



        Button leerMasPentavalenteDosis3 = findViewById(R.id.leerMasPentavalenteDosis3);
        leerMasPentavalenteDosis3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Al hacer clic en el botón, iniciar la actividad ReadMoreVaccineActivity
                Intent intent = new Intent(VaccineListPentavalente.this, com.example.babycare.DetailVaccinePentavalente3.class);
                startActivity(intent);
            }
        });



    }
}