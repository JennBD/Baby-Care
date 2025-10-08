package com.example.babycare;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.example.babycare.Clases.ApiUser;
import com.example.babycare.Clases.TemperatureData;
import com.example.babycare.Clases.TemperatureResponse;
import com.example.babycare.R;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class TemperatureActivity extends AppCompatActivity {

    private SwipeRefreshLayout swipeRefreshLayout; // Nueva referencia
    private ProgressBar progressBar;
    private TextView textView, fechaTextView, horaTextView, estadoTextView;
    private int valueProgress = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_temperature);

        // Inicializar SwipeRefreshLayout
        swipeRefreshLayout = findViewById(R.id.swipeRefreshLayout);
        swipeRefreshLayout.setOnRefreshListener(() -> {
            // Refrescar datos al deslizar
            cargarDatos();
        });

        // Configuración existente
        progressBar = findViewById(R.id.progress_circle);
        textView = findViewById(R.id.progressText);
        fechaTextView = findViewById(R.id.fechaInputTextView);
        horaTextView = findViewById(R.id.horaInputTextView);
        estadoTextView = findViewById(R.id.estadoInputTextView);

        // Mostrar el estado guardado en SharedPreferences
        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE);
        int estado = sharedPreferences.getInt("estadoTemperatura", 0); // 0 es el valor por defecto
        String estadoTexto;
        switch (estado) {
            case 1:
                estadoTexto = "Normal";
                break;
            case 2:
                estadoTexto = "Temperatura fría";
                break;
            case 3:
                estadoTexto = "Temperatura caliente";
                break;
            default:
                estadoTexto = "Estado desconocido";
        }
        estadoTextView.setText(estadoTexto);

        cargarDatos();
    }

    private void cargarDatos() {
        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE);
        String token = sharedPreferences.getString("token", null);
        String userId = sharedPreferences.getString("userId", null);
        int tipoUsuario = sharedPreferences.getInt("tipo_usuario", -1); // -1 como valor por defecto si no existe
        String babyId = sharedPreferences.getString("babyId", null);

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://x6b0ufpz05.execute-api.us-east-1.amazonaws.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiUser apiUser = retrofit.create(ApiUser.class);

        if (tipoUsuario == 1 && userId != null) {
            // Llamada para tipoUsuario == 1
            Call<TemperatureResponse> call = apiUser.getTemperatureData("Bearer " + token, userId);
            call.enqueue(new Callback<TemperatureResponse>() {
                @Override
                public void onResponse(Call<TemperatureResponse> call, Response<TemperatureResponse> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        List<TemperatureData> dataList = response.body().getMessage();
                        if (dataList != null && !dataList.isEmpty()) {
                            TemperatureData data = dataList.get(0);
                            updateUI(data);
                        } else {
                            Toast.makeText(TemperatureActivity.this, "Error: Datos de Temperatura no disponibles.", Toast.LENGTH_SHORT).show();
                        }
                    }
                    swipeRefreshLayout.setRefreshing(false);
                }

                @Override
                public void onFailure(Call<TemperatureResponse> call, Throwable t) {
                    Toast.makeText(TemperatureActivity.this, "Error al cargar los datos", Toast.LENGTH_SHORT).show();
                    swipeRefreshLayout.setRefreshing(false);
                }
            });
        } else if (tipoUsuario == 2 && babyId != null && userId != null) {
            // Llamada para tipoUsuario == 2
            Call<TemperatureResponse> call = apiUser.historyTemperatureForCaregiver("Bearer " + token, userId, babyId);
            call.enqueue(new Callback<TemperatureResponse>() {
                @Override
                public void onResponse(Call<TemperatureResponse> call, Response<TemperatureResponse> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        List<TemperatureData> dataList = response.body().getMessage();
                        if (dataList != null && !dataList.isEmpty()) {
                            TemperatureData data = dataList.get(0);
                            updateUI(data);
                        } else {
                            Toast.makeText(TemperatureActivity.this, "Error: Datos de Temperatura no disponibles.", Toast.LENGTH_SHORT).show();
                        }
                    }
                    swipeRefreshLayout.setRefreshing(false);
                }

                @Override
                public void onFailure(Call<TemperatureResponse> call, Throwable t) {
                    Toast.makeText(TemperatureActivity.this, "Error al cargar los datos", Toast.LENGTH_SHORT).show();
                    swipeRefreshLayout.setRefreshing(false);
                }
            });
        } else {
            Toast.makeText(this, "Error: Datos insuficientes o tipo de usuario no válido.", Toast.LENGTH_SHORT).show();
            swipeRefreshLayout.setRefreshing(false);
        }
    }




    private void updateUI(TemperatureData data) {
        String dateTime = data.getFecha();
        String formattedTime = formatTime(dateTime);
        String formattedDate = formatDate(dateTime);

        double temperature = data.getNivel_temperatura();
        valueProgress = (int) temperature; // Convertir a int si es necesario

        progressBar.setProgress(valueProgress);
        textView.setText(temperature + "°C");

        fechaTextView.setText(formattedDate);
        horaTextView.setText(formattedTime);

        // Guardamos el estado en SharedPreferences
        int estado = data.getEstado();
        saveTemperatureState(estado);

        // Actualizamos el texto del estado según el valor de estado
        String estadoTexto;
        switch (estado) {
            case 1:
                estadoTexto = "Normal";
                break;
            case 2:
                estadoTexto = "Temperatura fría";
                break;
            case 3:
                estadoTexto = "Temperatura caliente";
                break;
            default:
                estadoTexto = "Estado desconocido";
        }
        estadoTextView.setText(estadoTexto);
    }

    private void saveTemperatureState(int estado) {
        SharedPreferences preferences = getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putInt("estadoTemperatura", estado);
        editor.apply();
    }

    public static String formatTime(String dateTimeString) {
        try {
            SimpleDateFormat originalFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
            originalFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            Date date = originalFormat.parse(dateTimeString);

            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.add(Calendar.HOUR_OF_DAY, -6);
            Date adjustedDate = calendar.getTime();

            SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm");
            return timeFormat.format(adjustedDate);
        } catch (Exception e) {
            e.printStackTrace();
            return dateTimeString;
        }
    }

    public static String formatDate(String dateTimeString) {
        try {
            SimpleDateFormat originalFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
            Date date = originalFormat.parse(dateTimeString);

            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
            return dateFormat.format(date);
        } catch (Exception e) {
            e.printStackTrace();
            return dateTimeString;
        }
    }
}
