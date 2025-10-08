package com.example.babycare;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.SharedPreferences;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import com.example.babycare.Clases.ApiUser;
import com.example.babycare.Clases.SoundItem;
import com.example.babycare.Clases.SoundResponse;

import java.util.List;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

public class SoundListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private SoundAdapterList adapter;
    private RecyclerView.LayoutManager layoutManager;
    private SwipeRefreshLayout swipeRefreshLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sound_list);

        // Inicializa el SwipeRefreshLayout
        swipeRefreshLayout = findViewById(R.id.swipeRefreshLayout);

        // Inicializa RecyclerView
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setHasFixedSize(true);
        layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);

        // Configura el listener de SwipeRefreshLayout
        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                // Llama al método para refrescar los datos
                fetchData();
            }
        });

        // Llama a fetchData para cargar los datos al inicio
        fetchData();
    }

    private void fetchData() {
        // Mostrar el indicador de carga
        swipeRefreshLayout.setRefreshing(true);

        // Obtener datos de SharedPreferences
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

        // Crear una instancia de Retrofit
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://03hjvi13m0.execute-api.us-east-1.amazonaws.com")
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiUser apiUser = retrofit.create(ApiUser.class);

        // Llamadas según el tipo de usuario
        if (tipoUsuario == 1 && userId != null) {
            // Llamada para tipoUsuario == 1
            Call<SoundResponse> call = apiUser.getSoundData("Bearer " + token, userId);
            call.enqueue(new Callback<SoundResponse>() {
                @Override
                public void onResponse(@NonNull Call<SoundResponse> call, @NonNull Response<SoundResponse> response) {
                    // Deja de mostrar el indicador de carga
                    swipeRefreshLayout.setRefreshing(false);

                    if (response.isSuccessful() && response.body() != null && response.body().isSuccessful()) {
                        List<SoundItem> soundList = response.body().getMessage();
                        if (soundList != null && !soundList.isEmpty()) {
                            // Configurar el adaptador con los registros de sonido
                            adapter = new SoundAdapterList(soundList, SoundListActivity.this);
                            recyclerView.setAdapter(adapter);
                        } else {
                            Toast.makeText(SoundListActivity.this, "No se encontraron registros de sonido", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(SoundListActivity.this, "Error en la respuesta del servidor", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(@NonNull Call<SoundResponse> call, @NonNull Throwable t) {
                    // Deja de mostrar el indicador de carga
                    swipeRefreshLayout.setRefreshing(false);

                    Log.e("API Error", "Error: " + t.getMessage());
                    Toast.makeText(SoundListActivity.this, "Error en la conexión", Toast.LENGTH_SHORT).show();
                }
            });
        } else if (tipoUsuario == 2 && userId != null && babyId != null) {
            // Llamada para tipoUsuario == 2
            Call<SoundResponse> call = apiUser.historySoundForCaregiver("Bearer " + token, userId, babyId);
            call.enqueue(new Callback<SoundResponse>() {
                @Override
                public void onResponse(@NonNull Call<SoundResponse> call, @NonNull Response<SoundResponse> response) {
                    // Deja de mostrar el indicador de carga
                    swipeRefreshLayout.setRefreshing(false);

                    if (response.isSuccessful() && response.body() != null && response.body().isSuccessful()) {
                        List<SoundItem> soundList = response.body().getMessage();
                        if (soundList != null && !soundList.isEmpty()) {
                            // Configurar el adaptador con los registros de sonido
                            adapter = new SoundAdapterList(soundList, SoundListActivity.this);
                            recyclerView.setAdapter(adapter);
                        } else {
                            Toast.makeText(SoundListActivity.this, "No se encontraron registros de sonido", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(SoundListActivity.this, "Error en la respuesta del servidor", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(@NonNull Call<SoundResponse> call, @NonNull Throwable t) {
                    // Deja de mostrar el indicador de carga
                    swipeRefreshLayout.setRefreshing(false);

                    Log.e("API Error", "Error: " + t.getMessage());
                    Toast.makeText(SoundListActivity.this, "Error en la conexión", Toast.LENGTH_SHORT).show();
                }
            });
        } else {
            // Manejar el caso de datos insuficientes o tipoUsuario inválido
            Toast.makeText(this, "Datos insuficientes o tipo de usuario no válido", Toast.LENGTH_SHORT).show();
            swipeRefreshLayout.setRefreshing(false);
        }
    }

}
