package com.example.babycare.Vaccines;

import android.app.DatePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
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
import com.example.babycare.Clases.VaccinationResponse;
import com.example.babycare.Clases.Vaccination;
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

public class RegisterVaccinePentavalente3 extends AppCompatActivity {

    private TextInputEditText edadVacunaEditText;
    private TextInputEditText fechaEditText;
    private TextInputEditText lugarInyeccionEditText;
    private TextInputEditText lugarEditText;
    private TextInputEditText notasEditText;
    private Button submitButton;

    private Calendar calendar = Calendar.getInstance();
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register_vaccine_pentavalente3);

        // Inicializar los campos de entrada
        edadVacunaEditText = findViewById(R.id.edad_vacuna);
        fechaEditText = findViewById(R.id.fecha);
        lugarInyeccionEditText = findViewById(R.id.lugar_inyeccion);
        lugarEditText = findViewById(R.id.lugar);
        notasEditText = findViewById(R.id.notas);
        submitButton = findViewById(R.id.submitButton);

        // Configurar el DatePicker para el campo de fecha
        fechaEditText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new DatePickerDialog(RegisterVaccinePentavalente3.this, dateListener,
                        calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH),
                        calendar.get(Calendar.DAY_OF_MONTH)).show();
            }
        });

        // Configurar el dropdown para lugarInyeccion
        lugarInyeccionEditText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showLugarInyeccionPickerDialog();
            }
        });

        // Configurar el botón de envío
        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                registerVaccine();
            }
        });
    }

    private void registerVaccine() {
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
        int lugarInyeccion;
        if (lugarInyeccionStr.equals("Brazo Izquierdo")) {
            lugarInyeccion = 1;
        } else if (lugarInyeccionStr.equals("Brazo Derecho")) {
            lugarInyeccion = 2;
        } else {
            Toast.makeText(this, "Por favor, selecciona un lugar de inyección válido.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Recuperar el token y userId desde SharedPreferences
        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE);
        String token = sharedPreferences.getString("token", null);
        String userId = sharedPreferences.getString("userId", null);

        if (token == null || userId == null) {
            Toast.makeText(this, "No se encontró el token o userId.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Configurar el interceptor de logging
        HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
        logging.setLevel(HttpLoggingInterceptor.Level.BODY);

        // Crear el cliente OkHttp con el interceptor
        OkHttpClient client = new OkHttpClient.Builder()
                .addInterceptor(logging)
                .build();

        // Configurar Retrofit
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://poqrqdwh5j.execute-api.us-east-1.amazonaws.com/")
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiUser apiService = retrofit.create(ApiUser.class);

        // Crear el objeto de solicitud
        Vaccination vaccination = new Vaccination(edadVacuna, fecha, lugarInyeccion, lugar, notas);

        int tipoVacuna = 3; // O el valor correspondiente
        int dosis = 3; // O el valor correspondiente

        Call<VaccinationResponse> call = apiService.registerVaccine("Bearer " + token, userId, tipoVacuna, dosis, vaccination);

        call.enqueue(new Callback<VaccinationResponse>() {
            @Override
            public void onResponse(@NonNull Call<VaccinationResponse> call, @NonNull Response<VaccinationResponse> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(RegisterVaccinePentavalente3.this, "Vacuna registrada con éxito.", Toast.LENGTH_SHORT).show();
                } else {
                    String errorMessage = "Error al registrar la vacuna: " + response.code();
                    Toast.makeText(RegisterVaccinePentavalente3.this, errorMessage, Toast.LENGTH_SHORT).show();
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
            public void onFailure(@NonNull Call<VaccinationResponse> call, @NonNull Throwable t) {
                Toast.makeText(RegisterVaccinePentavalente3.this, "Error en la conexión: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showLugarInyeccionPickerDialog() {
        // Inflar el layout personalizado
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_number_picker, null);

        final NumberPicker numberPicker = dialogView.findViewById(R.id.dialog_number_picker);
        numberPicker.setMinValue(1);
        numberPicker.setMaxValue(2);

        // Descripciones para los valores
        final String[] descriptions = {"Brazo Izquierdo", "Brazo Derecho"};
        numberPicker.setDisplayedValues(descriptions);

        // Crear el diálogo
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Seleccionar Lugar de Inyección")
                .setView(dialogView)
                .setPositiveButton("Aceptar", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        int selectedValue = numberPicker.getValue();
                        lugarInyeccionEditText.setText(descriptions[selectedValue - 1]);
                    }
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private DatePickerDialog.OnDateSetListener dateListener = new DatePickerDialog.OnDateSetListener() {
        @Override
        public void onDateSet(android.widget.DatePicker view, int year, int month, int dayOfMonth) {
            calendar.set(Calendar.YEAR, year);
            calendar.set(Calendar.MONTH, month);
            calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
            fechaEditText.setText(dateFormat.format(calendar.getTime()));
        }
    };
}
