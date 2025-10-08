package com.example.babycare.Vaccines;

import android.app.DatePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.NumberPicker;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.babycare.Clases.ApiUser;
import com.example.babycare.Clases.VaccinationResponses;
import com.example.babycare.Clases.VaccinationUpdate;
import com.example.babycare.R;
import com.google.android.material.textfield.TextInputEditText;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class UpdateVaccinePentavalente1 extends AppCompatActivity {

    private TextInputEditText edadVacunaEditText;
    private TextInputEditText fechaEditText;
    private TextInputEditText lugarInyeccionEditText;
    private TextInputEditText lugarEditText;
    private TextInputEditText notasEditText;
    private Button submitButton;

    private Calendar calendar = Calendar.getInstance();
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
    private String idVacuna; // Variable para almacenar el ID de la vacuna

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_vaccine_pentavalente1);

        // Inicializar los campos de entrada
        edadVacunaEditText = findViewById(R.id.edad_vacuna);
        fechaEditText = findViewById(R.id.fecha);
        lugarInyeccionEditText = findViewById(R.id.lugar_inyeccion);
        lugarEditText = findViewById(R.id.lugar);
        notasEditText = findViewById(R.id.notas);
        submitButton = findViewById(R.id.submitButton);

        // Configurar el DatePicker para el campo de fecha
        fechaEditText.setOnClickListener(v -> new DatePickerDialog(UpdateVaccinePentavalente1.this, dateListener,
                calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)).show());

        // Configurar el dropdown para lugarInyeccion
        lugarInyeccionEditText.setOnClickListener(v -> showLugarInyeccionPickerDialog());

        // Rellenar los campos con datos del Intent
        loadVaccineDataFromIntent();

        // Configurar el botón de envío
        submitButton.setOnClickListener(v -> updateVaccine());
    }

    private void loadVaccineDataFromIntent() {
        Intent intent = getIntent();

        // Recuperar los datos enviados desde DetailVaccineBCG
        idVacuna = intent.getStringExtra("vaccine_id"); // Obtener el ID de la vacuna
        String edadVacuna = intent.getStringExtra("edad_vacuna");
        String fecha = intent.getStringExtra("fecha");
        String lugarInyeccion = intent.getStringExtra("lugar_inyeccion");
        String lugar = intent.getStringExtra("lugar");
        String notas = intent.getStringExtra("notas");

        // Validar que se recibió el ID de vacuna
        if (idVacuna == null) {
            Toast.makeText(this, "No se recibió el ID de la vacuna.", Toast.LENGTH_SHORT).show();
            finish(); // Cierra la actividad si el ID no está disponible
            return;
        }

        Log.d("Debug", "ID de vacuna recibido: " + idVacuna);

        // Rellenar los campos
        if (edadVacuna != null) edadVacunaEditText.setText(edadVacuna);

        // Formatear la fecha al formato dd-MM-yyyy
        if (fecha != null) {
            fechaEditText.setText(formatFecha(fecha));
        }

        // Validar y traducir el valor de lugarInyeccion
        if (lugarInyeccion != null) {
            switch (lugarInyeccion) {
                case "1":
                    lugarInyeccionEditText.setText("Brazo Izquierdo");
                    break;
                case "2":
                    lugarInyeccionEditText.setText("Brazo Derecho");
                    break;
                default:
                    lugarInyeccionEditText.setText("Lugar desconocido");
                    break;
            }
        }

        if (lugar != null) lugarEditText.setText(lugar);
        if (notas != null) notasEditText.setText(notas);
    }

    private String formatFecha(String fechaOriginal) {
        try {
            SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            SimpleDateFormat outputFormat = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault());
            return outputFormat.format(inputFormat.parse(fechaOriginal));
        } catch (Exception e) {
            e.printStackTrace();
            return fechaOriginal; // Devuelve la fecha original si ocurre un error
        }
    }

    private void updateVaccine() {
        // Obtener los datos del formulario
        String edadVacuna = edadVacunaEditText.getText().toString().trim();
        String fecha = fechaEditText.getText().toString().trim();
        String lugarInyeccionStr = lugarInyeccionEditText.getText().toString().trim();
        String lugar = lugarEditText.getText().toString().trim();
        String notas = notasEditText.getText().toString().trim();

        // Validar los campos de entrada
        if (edadVacuna.isEmpty() || fecha.isEmpty() || lugarInyeccionStr.isEmpty() || lugar.isEmpty()) {
            Toast.makeText(this, "Por favor, completa todos los campos obligatorios.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Parsear el lugar de inyección
        int lugarInyeccion = lugarInyeccionStr.equals("Brazo Izquierdo") ? 1 : 2;

        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE);
        String token = sharedPreferences.getString("token", null);
        String userId = sharedPreferences.getString("userId", null);

        if (token == null || userId == null || idVacuna == null) {
            Toast.makeText(this, "No se encontró el token, userId o ID de vacuna.", Toast.LENGTH_SHORT).show();
            return;
        }

        HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
        logging.setLevel(HttpLoggingInterceptor.Level.BODY);

        OkHttpClient client = new OkHttpClient.Builder()
                .addInterceptor(logging)
                .build();

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://poqrqdwh5j.execute-api.us-east-1.amazonaws.com/")
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiUser apiService = retrofit.create(ApiUser.class);

        VaccinationUpdate vaccinationUpdate = new VaccinationUpdate(idVacuna, edadVacuna, fecha, lugar, notas, lugarInyeccion);
        int tipoVacuna = 3; // O el valor correspondiente
        int dosis = 1; // O el valor correspondiente

        Call<VaccinationResponses> call = apiService.updateVaccination("Bearer " + token, userId, tipoVacuna, dosis, vaccinationUpdate);

        call.enqueue(new Callback<VaccinationResponses>() {
            @Override
            public void onResponse(@NonNull Call<VaccinationResponses> call, @NonNull Response<VaccinationResponses> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(UpdateVaccinePentavalente1.this, "Vacuna actualizada con éxito.", Toast.LENGTH_SHORT).show();
                } else {
                    String errorMessage = "Error al registrar la vacuna: " + response.code();
                    Toast.makeText(UpdateVaccinePentavalente1.this, errorMessage, Toast.LENGTH_SHORT).show();
                    Log.d("TokenDebug", "Token utilizado: [" + token + "]");
                    if (response.errorBody() != null) {
                        try {
                            String errorResponse = response.errorBody().string();
                            Log.d("Error", "Error en el registro: " + errorResponse);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            }

            @Override
            public void onFailure(@NonNull Call<VaccinationResponses> call, @NonNull Throwable t) {
                Toast.makeText(UpdateVaccinePentavalente1.this, "Error en la conexión: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showLugarInyeccionPickerDialog() {
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_number_picker, null);

        final NumberPicker numberPicker = dialogView.findViewById(R.id.dialog_number_picker);
        numberPicker.setMinValue(1);
        numberPicker.setMaxValue(2);

        final String[] descriptions = {"Brazo Izquierdo", "Brazo Derecho"};
        numberPicker.setDisplayedValues(descriptions);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Seleccionar Lugar de Inyección")
                .setView(dialogView)
                .setPositiveButton("Aceptar", (dialog, which) -> {
                    int selectedValue = numberPicker.getValue();
                    lugarInyeccionEditText.setText(descriptions[selectedValue - 1]);
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private DatePickerDialog.OnDateSetListener dateListener = (view, year, month, dayOfMonth) -> {
        calendar.set(Calendar.YEAR, year);
        calendar.set(Calendar.MONTH, month);
        calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
        fechaEditText.setText(dateFormat.format(calendar.getTime()));
    };
}
