package com.example.babycare;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Date;


import androidx.appcompat.app.AppCompatActivity;

import com.example.babycare.Clases.Growth;

public class GrowthActivity extends AppCompatActivity {

    private TextView babyName;
    private TextView fechaRegistro;
    private TextView altura;
    private TextView perimetroCefalico;
    private TextView peso;
    private TextView notas;
    private Button modificarPerfilBebe;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_growth);

        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE);
        int tipoUsuario = sharedPreferences.getInt("tipo_usuario", -1);

        // Inicializar vistas
        //babyName = findViewById(R.id.babyName);
        fechaRegistro = findViewById(R.id.activity_growth_fechaRegistro);
        altura = findViewById(R.id.activity_growth_altura);
        perimetroCefalico = findViewById(R.id.activity_growth_perimetroCefalico);
        peso = findViewById(R.id.activity_growth_peso);
        notas = findViewById(R.id.activity_growth_notas);
        modificarPerfilBebe = findViewById(R.id.activity_growth_modificarPerfilBebe);

        // Obtener el registro de crecimiento pasado en la Intent
        Growth growthRecord = (Growth) getIntent().getSerializableExtra("growth_record");
        if (growthRecord != null) {
            // Formato de salida deseado
            SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd");
            outputFormat.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));

            try {
                // Convertir el formato ISO 8601 a un objeto Date
                Instant instant = Instant.parse(growthRecord.getFecha());
                Date date = Date.from(instant);

                // Formatear la fecha al formato deseado
                String formattedDate = outputFormat.format(date);
                fechaRegistro.setText(formattedDate);
            } catch (Exception e) {
                e.printStackTrace();
                fechaRegistro.setText(growthRecord.getFecha()); // En caso de error, muestra la fecha original
            }

            altura.setText(String.format("%s cm", growthRecord.getAltura()));
            perimetroCefalico.setText(String.format("%s cm", growthRecord.getDiametroCefalico()));
            peso.setText(String.format("%s kg", growthRecord.getPeso()));
            notas.setText(growthRecord.getNotas());
        }




        if (tipoUsuario == 2) {
            modificarPerfilBebe.setVisibility(View.GONE);
            modificarPerfilBebe.setOnClickListener(v -> {
                Intent intent = new Intent(GrowthActivity.this, GrowthActivityUpdate.class);
                intent.putExtra("growth_record", growthRecord);
                startActivity(intent);
            });
        } else if (tipoUsuario == 1) {
            modificarPerfilBebe.setOnClickListener(v -> {
                Intent intent = new Intent(GrowthActivity.this, GrowthActivityUpdate.class);
                intent.putExtra("growth_record", growthRecord);
                startActivity(intent);
            });
        }



        // Configurar el botón para modificar la información del bebé
        /*modificarPerfilBebe.setOnClickListener(v -> {
            Intent intent = new Intent(GrowthActivity.this, GrowthActivityUpdate.class);
            intent.putExtra("growth_record", growthRecord);
            startActivity(intent);
        });*/
    }
}
