package com.example.babycare;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.NumberPicker;
import android.widget.Toast;

import com.example.babycare.Clases.LactationData;
import com.example.babycare.Clases.LactationResponse;
import com.example.babycare.Clases.ApiUser;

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

public class RegisterBreastfeedingActivity extends AppCompatActivity {

    private DatePickerDialog datePickerDialog;
    private EditText fechaBreastfeedingEditText, nombreEditText, horaInicioEditText, horaFinEditText, senoEditText, notasEditText;
    private Button registerButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register_breastfeeding);
        initDatePicker();

        nombreEditText = findViewById(R.id.nombreEditText);
        fechaBreastfeedingEditText = findViewById(R.id.fechaBreastfeedingEditText);
        horaInicioEditText = findViewById(R.id.horaInicioEditText);
        horaFinEditText = findViewById(R.id.horaFinEditText);
        senoEditText = findViewById(R.id.senoEditText);
        notasEditText = findViewById(R.id.notasEditText);
        registerButton = findViewById(R.id.registerButton);

        registerButton.setOnClickListener(v -> registerLactation());

        // Configurar los campos de fecha y seno
        fechaBreastfeedingEditText.setOnClickListener(this::openDatePicker);
        senoEditText.setOnClickListener(v -> openBreastfeedingPicker());
    }

    private void initDatePicker() {
        DatePickerDialog.OnDateSetListener dateSetListener = (view, year, month, day) -> {
            month = month + 1; // Ajustar el mes
            Calendar selectedDate = Calendar.getInstance();
            selectedDate.set(year, month - 1, day);
            fechaBreastfeedingEditText.setText(formatDate(selectedDate));
        };

        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH);
        int day = cal.get(Calendar.DAY_OF_MONTH);

        int style = AlertDialog.THEME_HOLO_LIGHT;

        datePickerDialog = new DatePickerDialog(this, style, dateSetListener, year, month, day);
    }

    private String formatDate(Calendar calendar) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        return dateFormat.format(calendar.getTime());
    }

    public void openDatePicker(View view) {
        if (datePickerDialog != null && !datePickerDialog.isShowing()) {
            datePickerDialog.show();
        }
    }

    private void openBreastfeedingPicker() {
        // Inflar el diseño personalizado
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_number_picker, null);

        final NumberPicker numberPicker = dialogView.findViewById(R.id.dialog_number_picker);
        numberPicker.setMinValue(1);
        numberPicker.setMaxValue(2);

        // Descripciones de las opciones
        final String[] descriptions = {"Seno Izquierdo", "Seno Derecho"};
        numberPicker.setDisplayedValues(descriptions);

        // Crear el diálogo
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Seleccionar seno")
                .setView(dialogView)
                .setPositiveButton("Aceptar", (dialog, which) -> {
                    int selectedValue = numberPicker.getValue();
                    senoEditText.setTag(selectedValue); // Guardar el valor numérico como tag
                    senoEditText.setText(descriptions[selectedValue - 1]); // Mostrar descripción
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private void registerLactation() {
        // Validaciones similares al código original
        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE);
        String token = sharedPreferences.getString("token", null);
        String userId = sharedPreferences.getString("userId", null);

        LactationData lactationData = new LactationData();
        lactationData.setNombre(nombreEditText.getText().toString());
        lactationData.setFecha(fechaBreastfeedingEditText.getText().toString());
        lactationData.setHora_inicio(horaInicioEditText.getText().toString());
        lactationData.setHora_fin(horaFinEditText.getText().toString());
        Integer seno = (Integer) senoEditText.getTag();
        if (seno == null) {
            Toast.makeText(this, "Por favor selecciona un seno.", Toast.LENGTH_SHORT).show();
            return;
        }
        lactationData.setSeno(seno);
        lactationData.setNotas(notasEditText.getText().toString());

        // Retrofit setup remains unchanged
        HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
        loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        OkHttpClient client = new OkHttpClient.Builder()
                .addInterceptor(loggingInterceptor)
                .build();

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://d4cbj7f7if.execute-api.us-east-1.amazonaws.com")
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiUser apiUser = retrofit.create(ApiUser.class);
        Call<LactationResponse> call = apiUser.postLactationData("Bearer " + token, userId, lactationData);

        call.enqueue(new Callback<LactationResponse>() {
            @Override
            public void onResponse(@NonNull Call<LactationResponse> call, @NonNull Response<LactationResponse> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(RegisterBreastfeedingActivity.this, "Registro exitoso", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(RegisterBreastfeedingActivity.this, "Error en el registro", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<LactationResponse> call, @NonNull Throwable t) {
                Toast.makeText(RegisterBreastfeedingActivity.this, "Fallo en el registro", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
