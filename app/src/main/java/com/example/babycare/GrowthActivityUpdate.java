package com.example.babycare;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.NumberPicker;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.babycare.Clases.ApiUser;
import com.example.babycare.Clases.Growth;
import com.example.babycare.Clases.GrowthUpdate;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class GrowthActivityUpdate extends AppCompatActivity {

    private EditText fechaRegistro;
    private EditText altura;
    private EditText perimetroCefalico;
    private EditText peso;
    private EditText notas;
    private Button guardarCambios;
    private Growth growthRecord;
    private DatePickerDialog datePickerDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_growth_update);


        // Inicializar vistas
        fechaRegistro = findViewById(R.id.activity_growth_update_fechaRegistro);
        altura = findViewById(R.id.activity_growth_update_altura);
        perimetroCefalico = findViewById(R.id.activity_growth_update_perimetroCefalico);
        peso = findViewById(R.id.activity_growth_update_peso);
        notas = findViewById(R.id.activity_growth_update_notas);
        guardarCambios = findViewById(R.id.activity_growth_update_guardarCambios);

        initDatePicker();
        fechaRegistro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                datePickerDialog.show();
            }
        });

        // Obtener el registro de crecimiento pasado en la Intent
        growthRecord = (Growth) getIntent().getSerializableExtra("growth_record");
        if (growthRecord != null) {
            // Mostrar los datos en las vistas
            fechaRegistro.setText(formatDateToDisplay(growthRecord.getFecha()));
            //fechaRegistro.setText(growthRecord.getFecha());
            altura.setText(String.valueOf(growthRecord.getAltura()));
            perimetroCefalico.setText(String.valueOf(growthRecord.getDiametroCefalico()));
            peso.setText(String.valueOf(growthRecord.getPeso()));
            notas.setText(growthRecord.getNotas());
        }

        // Configurar el botón para guardar los cambios
        guardarCambios.setOnClickListener(v -> {
            // Crear un objeto GrowthUpdate con los datos actuales
            GrowthUpdate growthUpdate = new GrowthUpdate(
                    growthRecord.getId(),
                    fechaRegistro.getText().toString(),
                    Float.parseFloat(altura.getText().toString()),
                    Float.parseFloat(perimetroCefalico.getText().toString()),
                    Float.parseFloat(peso.getText().toString()),
                    notas.getText().toString()
            );

            // Configurar interceptor para el logging HTTP
            HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
            loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
            OkHttpClient client = new OkHttpClient.Builder()
                    .addInterceptor(loggingInterceptor)
                    .build();

            // Crear una instancia de la interfaz ApiUser
            Retrofit retrofit = new Retrofit.Builder()
                    .baseUrl("https://zcio8n6vud.execute-api.us-east-1.amazonaws.com")
                    .client(client)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();

            // Obtener el token y userId de SharedPreferences
            SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE);
            String token = sharedPreferences.getString("token", null);
            String userId = sharedPreferences.getString("userId", null);

            ApiUser apiUser = retrofit.create(ApiUser.class);

            // Llamar al método correspondiente para actualizar los registros de crecimiento
            Call<Void> call = apiUser.updateGrowthRecord("Bearer " + token, userId, growthUpdate);
            call.enqueue(new Callback<Void>() {
                @Override
                public void onResponse(Call<Void> call, Response<Void> response) {
                    if (response.isSuccessful()) {
                        Toast.makeText(GrowthActivityUpdate.this, "Registro actualizado con éxito", Toast.LENGTH_SHORT).show();
                        // Regresar a la actividad previa
                        Intent intent = new Intent(GrowthActivityUpdate.this, GrowthListActivity.class);
                        startActivity(intent);
                        finish();
                    } else {
                        Toast.makeText(GrowthActivityUpdate.this, "Error al actualizar el registro", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<Void> call, Throwable t) {
                    Toast.makeText(GrowthActivityUpdate.this, "Error en la actualización", Toast.LENGTH_SHORT).show();
                }
            });
        });
    }


    private void initDatePicker() {
        DatePickerDialog.OnDateSetListener dateSetListener = (view, year, month, dayOfMonth) -> {
            Calendar selectedDate = Calendar.getInstance();
            selectedDate.set(Calendar.YEAR, year);
            selectedDate.set(Calendar.MONTH, month);
            selectedDate.set(Calendar.DAY_OF_MONTH, dayOfMonth);
            selectedDate.set(Calendar.HOUR_OF_DAY, 0); // Establece la hora a medianoche
            selectedDate.set(Calendar.MINUTE, 0);
            selectedDate.set(Calendar.SECOND, 0);
            selectedDate.set(Calendar.MILLISECOND, 0);
            fechaRegistro.setText(formatDate(selectedDate));
        };

        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH);
        int day = cal.get(Calendar.DAY_OF_MONTH);

        datePickerDialog = new DatePickerDialog(this, AlertDialog.THEME_HOLO_LIGHT, dateSetListener, year, month, day);
    }


    private String formatDate(Calendar calendar) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        return dateFormat.format(calendar.getTime());
    }


    private String formatDateToDisplay(String date) {
        try {
            // Configuración del formato de entrada y salida
            SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            inputFormat.setTimeZone(java.util.TimeZone.getTimeZone("UTC")); // Interpretar como UTC

            SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            outputFormat.setTimeZone(java.util.TimeZone.getDefault()); // Convertir a la zona horaria local

            // Convertir la fecha de entrada a un objeto Date
            Date parsedDate = inputFormat.parse(date);

            // Agregar un día
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(parsedDate);
            calendar.add(Calendar.DAY_OF_MONTH, 1); // Incrementar un día

            // Formatear la nueva fecha y devolverla
            return outputFormat.format(calendar.getTime());
        } catch (Exception e) {
            e.printStackTrace();
            return date; // En caso de error, devuelve la fecha original
        }
    }


}
