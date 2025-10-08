package com.example.babycare;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import androidx.appcompat.app.AppCompatActivity;

import com.example.babycare.Clases.LactationData;

import java.text.SimpleDateFormat;
import java.util.Locale;

public class LactationDetailActivity extends AppCompatActivity {
    private TextView tvNombre, tvFecha, tvHoraInicio, tvHoraFin, tvSeno, tvNotas;
    private Button btnModificarToma;
    private SwipeRefreshLayout swipeRefreshLayout;
    LactationData record;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lactation_detail);

        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE);
        int tipoUsuario = sharedPreferences.getInt("tipo_usuario", -1);

        swipeRefreshLayout = findViewById(R.id.swipe_refresh_layout);
        tvNombre = findViewById(R.id.activity_lactation_detail_nombre);
        tvFecha = findViewById(R.id.activity_lactation_detail_fecha);
        tvHoraInicio = findViewById(R.id.activity_lactation_detail_horaInicio);
        tvHoraFin = findViewById(R.id.activity_lactation_detail_horaFin);
        tvSeno = findViewById(R.id.activity_lactation_detail_seno);
        tvNotas = findViewById(R.id.activity_lactation_detail_notas);
        btnModificarToma = findViewById(R.id.activity_lactation_detail_modificarToma);

        // Obtener los datos pasados desde la lista
        record = (LactationData) getIntent().getSerializableExtra("lactation_data");

        // Configurar SwipeRefreshLayout
        swipeRefreshLayout.setOnRefreshListener(() -> {
            // Aquí recargarías los datos desde tu fuente, por ejemplo, una API
            refreshData();
        });

        // Mostrar datos iniciales
        if (record != null) {
            displayRecordData();
        } else {
            Log.e("LactationDetailActivity", "Error: Datos de lactancia no disponibles.");
            Toast.makeText(this, "Error: Datos de lactancia no disponibles.", Toast.LENGTH_SHORT).show();
            finish();
        }

        if (tipoUsuario == 2) {
            btnModificarToma.setVisibility(View.GONE);
            btnModificarToma.setOnClickListener(v -> {
                if (record != null) {
                    Intent editIntent = new Intent(LactationDetailActivity.this, LactationEditActivity.class);
                    editIntent.putExtra("lactation_data", record);
                    startActivity(editIntent);
                } else {
                    Toast.makeText(LactationDetailActivity.this, "Error: Datos de lactancia no disponibles.", Toast.LENGTH_SHORT).show();
                }
            });
        } else if (tipoUsuario == 1) {
            btnModificarToma.setOnClickListener(v -> {
                if (record != null) {
                    Intent editIntent = new Intent(LactationDetailActivity.this, LactationEditActivity.class);
                    editIntent.putExtra("lactation_data", record);
                    startActivity(editIntent);
                } else {
                    Toast.makeText(LactationDetailActivity.this, "Error: Datos de lactancia no disponibles.", Toast.LENGTH_SHORT).show();
                }
            });
        }
    }

    /**
     * Muestra los datos del registro en la interfaz
     */
    private void displayRecordData() {
        tvNombre.setText(record.getNombre());
        tvFecha.setText(formatDateToDisplay(record.getFecha()));
        tvHoraInicio.setText(record.getHora_inicio());
        tvHoraFin.setText(record.getHora_fin());
        tvSeno.setText(getSenoDescription(record.getSeno()));
        tvNotas.setText(record.getNotas());
    }

    /**
     * Simula la recarga de datos en el SwipeRefreshLayout
     */
    private void refreshData() {
        swipeRefreshLayout.setRefreshing(true);
        // Simulación de recarga de datos (puedes reemplazar esto con una llamada a tu API o base de datos)
        swipeRefreshLayout.postDelayed(() -> {
            if (record != null) {
                displayRecordData();
                Toast.makeText(this, "Datos actualizados correctamente", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "No hay datos para actualizar.", Toast.LENGTH_SHORT).show();
            }
            swipeRefreshLayout.setRefreshing(false);
        }, 1500); // Simula un retraso de 1.5 segundos
    }

    private String formatDateToDisplay(String date) {
        try {
            SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            return outputFormat.format(inputFormat.parse(date));
        } catch (Exception e) {
            e.printStackTrace();
            return date; // Devuelve la fecha original si ocurre un error
        }
    }

    private String getSenoDescription(int seno) {
        if (seno == 1) {
            return "Seno Izquierdo";
        } else if (seno == 2) {
            return "Seno Derecho";
        } else {
            return "Desconocido"; // Manejo de valores inesperados
        }
    }
}