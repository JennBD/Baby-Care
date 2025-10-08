package com.example.babycare;

import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Toast;

import com.example.babycare.Clases.ApiUser;
import com.example.babycare.Clases.Growth;
import com.example.babycare.Clases.GrowthRegister;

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

public class RegisterGrowthActivity extends AppCompatActivity {

    private DatePickerDialog datePickerDialog;
    private EditText fechaGrowthEditText, alturaEditText, diametroCefalicoEditText, pesoEditText, notasEditText;
    private Button registrarButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register_growth);

        initDatePicker();
        fechaGrowthEditText = findViewById(R.id.activity_register_growth_fecha);
        alturaEditText = findViewById(R.id.activity_register_growth_altura);
        diametroCefalicoEditText = findViewById(R.id.activity_register_growth_diametroCefalico);
        pesoEditText = findViewById(R.id.activity_register_growth_peso);
        notasEditText = findViewById(R.id.activity_register_growth_notas);
        registrarButton = findViewById(R.id.activity_register_growth_registrarButton);

        registrarButton.setOnClickListener(v -> registrarCrecimiento());
    }

    private void registrarCrecimiento() {
        String fecha = fechaGrowthEditText.getText().toString();
        float altura = Float.parseFloat(alturaEditText.getText().toString());
        float diametroCefalico = Float.parseFloat(diametroCefalicoEditText.getText().toString());
        float peso = Float.parseFloat(pesoEditText.getText().toString());
        String notas = notasEditText.getText().toString();

        GrowthRegister growth = new GrowthRegister(fecha, altura, diametroCefalico, peso, notas);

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

        // Llamar al método correspondiente para crear un nuevo registro de crecimiento
        Call<Void> call = apiUser.createGrowthRecord("Bearer " + token, userId, growth);
        call.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(RegisterGrowthActivity.this, "Registro creado con éxito", Toast.LENGTH_SHORT).show();
                    // Regresar a la actividad previa
                    Intent intent = new Intent(RegisterGrowthActivity.this, GrowthListActivity.class);
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(RegisterGrowthActivity.this, "Error al crear el registro", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Toast.makeText(RegisterGrowthActivity.this, "Error en la creación del registro", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void initDatePicker() {
        DatePickerDialog.OnDateSetListener dateSetListener = (datePicker, year, month, day) -> {
            // Ajustar el valor del mes restando 1
            month = month + 1;
            Calendar selectedDate = Calendar.getInstance();
            selectedDate.set(year, month - 1, day); // Restar 1 al mes
            fechaGrowthEditText.setText(formatDate(selectedDate));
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
        datePickerDialog.show();
    }
}
