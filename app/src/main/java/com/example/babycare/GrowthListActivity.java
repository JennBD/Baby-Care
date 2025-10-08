package com.example.babycare;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.babycare.Clases.ApiUser;
import com.example.babycare.Clases.Growth;
import com.example.babycare.Clases.GrowthResponse;

import java.util.List;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class GrowthListActivity extends AppCompatActivity {

    private RecyclerView recyclerViewGrowth;
    private GrowthListAdapter growthListAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_growth_list);

        // Inicializar vistas
        recyclerViewGrowth = findViewById(R.id.recyclerViewGrowth);
        recyclerViewGrowth.setLayoutManager(new LinearLayoutManager(this));

        // Obtener el token y userId de SharedPreferences
        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE);
        String token = sharedPreferences.getString("token", null);
        String userId = sharedPreferences.getString("userId", null);
        int tipoUsuario = sharedPreferences.getInt("tipo_usuario", -1); // -1 como valor por defecto si no existe
        String babyId = sharedPreferences.getString("babyId", null);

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

        ApiUser apiUser = retrofit.create(ApiUser.class);

        if (tipoUsuario == 2 && babyId != null) {
        // Llamar al método correspondiente para obtener los registros de crecimiento
        Call<GrowthResponse> call = apiUser.showGrowthDataForCaregiver("Bearer " + token, userId, babyId);
        call.enqueue(new Callback<GrowthResponse>() {
            @Override
            public void onResponse(@NonNull Call<GrowthResponse> call, @NonNull Response<GrowthResponse> response) {
                if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                    List<Growth> growthList = response.body().getData();
                    if (growthList != null && !growthList.isEmpty()) {
                        // Configurar el adaptador con los registros de crecimiento
                        growthListAdapter = new GrowthListAdapter(growthList, GrowthListActivity.this);
                        recyclerViewGrowth.setAdapter(growthListAdapter);
                    } else {
                        Toast.makeText(GrowthListActivity.this, "No se encontraron registros de crecimiento", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(GrowthListActivity.this, "Error en la respuesta del servidor", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<GrowthResponse> call, Throwable t) {
                Log.e("API Error", "Error: " + t.getMessage());
            }
        });
    } else if (tipoUsuario == 1 && userId != null) {
            // Llamar al método correspondiente para obtener los registros de crecimiento
            Call<GrowthResponse> call = apiUser.getGrowthRecords("Bearer " + token, userId);
            call.enqueue(new Callback<GrowthResponse>() {
                @Override
                public void onResponse(@NonNull Call<GrowthResponse> call, @NonNull Response<GrowthResponse> response) {
                    if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                        List<Growth> growthList = response.body().getData();
                        if (growthList != null && !growthList.isEmpty()) {
                            // Configurar el adaptador con los registros de crecimiento
                            growthListAdapter = new GrowthListAdapter(growthList, GrowthListActivity.this);
                            recyclerViewGrowth.setAdapter(growthListAdapter);
                        } else {
                            Toast.makeText(GrowthListActivity.this, "No se encontraron registros de crecimiento", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(GrowthListActivity.this, "Error en la respuesta del servidor", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<GrowthResponse> call, Throwable t) {
                    Log.e("API Error", "Error: " + t.getMessage());
                }
            });
        }

        // Configurar botón para registrar nuevo crecimiento
        Button buttonRegisterGrowth = findViewById(R.id.buttonRegisterGrowth);
        if (tipoUsuario == 2) {
            buttonRegisterGrowth.setVisibility(View.GONE); // Oculta el botón
        } else if (tipoUsuario == 1) {
            buttonRegisterGrowth.setVisibility(View.VISIBLE); // Asegura que el botón sea visible
        }

        buttonRegisterGrowth.setOnClickListener(view -> {
            Intent intent = new Intent(GrowthListActivity.this, RegisterGrowthActivity.class);
            startActivity(intent);
        });
    }
}
