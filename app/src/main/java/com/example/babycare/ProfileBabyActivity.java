package com.example.babycare;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.example.babycare.Clases.ApiUser;
import com.example.babycare.Clases.Baby;
import com.example.babycare.Clases.BabyResponse;

import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ProfileBabyActivity extends AppCompatActivity {

    private SwipeRefreshLayout swipeRefreshLayout;
    private TextView profileNombreApellidos;
    private TextView profileBabyNombre;
    private TextView profileBabyApellido;
    private TextView profileBabyFechaNacimiento;
    private TextView profileBabyGenero;
    private TextView profileBabyGrupoSanguineo;
    private TextView profileBabyAlergias;
    private TextView profileBabyCondicionesMedicas;
    private BabyResponse baby;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_baby);

        // Inicializar SwipeRefreshLayout
        swipeRefreshLayout = findViewById(R.id.swipe_refresh_layout);

        // Configurar SwipeRefreshLayout
        swipeRefreshLayout.setOnRefreshListener(() -> {
            // Recargar datos al deslizar hacia abajo
            fetchBabyData();
        });

        // Inicializar vistas
        profileBabyNombre = findViewById(R.id.profile_baby_nombre);
        profileBabyApellido = findViewById(R.id.profile_baby_apellido);
        profileBabyFechaNacimiento = findViewById(R.id.profile_baby_fecha_nacimiento);
        profileBabyGenero = findViewById(R.id.profile_baby_genero);
        profileBabyGrupoSanguineo = findViewById(R.id.profile_baby_grupo_sanguineo);
        profileBabyAlergias = findViewById(R.id.profile_baby_alergias);
        profileBabyCondicionesMedicas = findViewById(R.id.profile_baby_condiciones_medicas);

        // Configurar botón para ir a RegisterBabyActivity
        Button btnRegisterBaby = findViewById(R.id.register_baby);
        btnRegisterBaby.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ProfileBabyActivity.this, RegisterBabyActivity.class);
                startActivity(intent);
            }
        });

        // Cargar los datos inicialmente
        fetchBabyData();
    }

    private void fetchBabyData() {
        // Obtener el token, userId, tipoUsuario y babyId de SharedPreferences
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
                .baseUrl("https://wozoj1yusj.execute-api.us-east-1.amazonaws.com")
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiUser apiUser = retrofit.create(ApiUser.class);

        if (tipoUsuario == 2 && babyId != null) {
            Call<Baby> call = apiUser.showBabyForCaregiver("Bearer " + token, userId, babyId);

            call.enqueue(new Callback<Baby>() {
                @Override
                public void onResponse(@NonNull Call<Baby> call, @NonNull Response<Baby> response) {
                    swipeRefreshLayout.setRefreshing(false); // Detener la animación
                    if (response.isSuccessful() && response.body() != null && response.body().isSuccessful()) {
                        List<Baby.Message> messages = response.body().getMessage();
                        if (messages != null && !messages.isEmpty()) {
                            List<BabyResponse> bebes = messages.get(0).getBebes();
                            if (bebes != null && !bebes.isEmpty()) {
                                baby = bebes.get(0); // Almacenar la información del bebé

                                Button btnRegisterBaby = findViewById(R.id.register_baby);
                                btnRegisterBaby.setVisibility(View.GONE);
                                // Actualizar la interfaz de usuario con los datos del bebé
                                updateBabyInfo(baby);

                                // Configurar botón de regresar
                                Button button = findViewById(R.id.profile_baby_modificar_perfil);
                                button.setVisibility(View.GONE);
                                button.setOnClickListener(view -> {
                                    Intent intent = new Intent(ProfileBabyActivity.this, UpdateBabyActivity.class);
                                    intent.putExtra("baby", (Serializable) baby); // Pasar la información del bebé a la actividad de actualización
                                    startActivity(intent);
                                });
                            } else {
                                Toast.makeText(ProfileBabyActivity.this, "No se encontraron datos del bebé", Toast.LENGTH_SHORT).show();
                                Button btnRegisterBaby = findViewById(R.id.register_baby);
                                btnRegisterBaby.setVisibility(View.VISIBLE);
                                Button button = findViewById(R.id.profile_baby_modificar_perfil);
                                button.setVisibility(View.GONE);
                                button.setOnClickListener(view -> {
                                    Intent intent = new Intent(ProfileBabyActivity.this, UpdateBabyActivity.class);
                                    intent.putExtra("baby", (Serializable) baby); // Pasar la información del bebé a la actividad de actualización
                                    startActivity(intent);
                                });
                            }
                        } else {
                            Toast.makeText(ProfileBabyActivity.this, "No se encontraron mensajes en la respuesta", Toast.LENGTH_SHORT).show();
                            Button btnRegisterBaby = findViewById(R.id.register_baby);
                            btnRegisterBaby.setVisibility(View.GONE);
                        }
                    } else {
                        Toast.makeText(ProfileBabyActivity.this, "Error en la respuesta del servidor", Toast.LENGTH_SHORT).show();
                        Button btnRegisterBaby = findViewById(R.id.register_baby);
                        btnRegisterBaby.setVisibility(View.GONE);
                    }
                }

                @Override
                public void onFailure(Call<Baby> call, Throwable t) {
                    swipeRefreshLayout.setRefreshing(false); // Detener la animación
                    Log.e("API Error", "Error: " + t.getMessage());
                }
            });

        } else if (tipoUsuario == 1 && userId != null) {
            Call<Baby> call = apiUser.getBabyInformation("Bearer " + token, userId);

            call.enqueue(new Callback<Baby>() {
                @Override
                public void onResponse(@NonNull Call<Baby> call, @NonNull Response<Baby> response) {
                    swipeRefreshLayout.setRefreshing(false); // Detener la animación
                    if (response.isSuccessful() && response.body() != null && response.body().isSuccessful()) {
                        List<Baby.Message> messages = response.body().getMessage();
                        if (messages != null && !messages.isEmpty()) {
                            List<BabyResponse> bebes = messages.get(0).getBebes();
                            if (bebes != null && !bebes.isEmpty()) {
                                baby = bebes.get(0); // Almacenar la información del bebé

                                Button btnRegisterBaby = findViewById(R.id.register_baby);
                                btnRegisterBaby.setVisibility(View.GONE);
                                // Actualizar la interfaz de usuario con los datos del bebé
                                updateBabyInfo(baby);

                                // Configurar botón de regresar
                                Button button = findViewById(R.id.profile_baby_modificar_perfil);
                                button.setOnClickListener(view -> {
                                    Intent intent = new Intent(ProfileBabyActivity.this, UpdateBabyActivity.class);
                                    intent.putExtra("baby", (Serializable) baby); // Pasar la información del bebé a la actividad de actualización
                                    startActivity(intent);
                                });
                            } else {
                                Toast.makeText(ProfileBabyActivity.this, "No se encontraron datos del bebé", Toast.LENGTH_SHORT).show();
                                Button btnRegisterBaby = findViewById(R.id.register_baby);
                                btnRegisterBaby.setVisibility(View.VISIBLE);
                                Button button = findViewById(R.id.profile_baby_modificar_perfil);
                                button.setVisibility(View.GONE);
                                button.setOnClickListener(view -> {
                                    Intent intent = new Intent(ProfileBabyActivity.this, UpdateBabyActivity.class);
                                    intent.putExtra("baby", (Serializable) baby); // Pasar la información del bebé a la actividad de actualización
                                    startActivity(intent);
                                });
                            }
                        } else {
                            Toast.makeText(ProfileBabyActivity.this, "No se encontraron mensajes en la respuesta", Toast.LENGTH_SHORT).show();
                            Button btnRegisterBaby = findViewById(R.id.register_baby);
                            btnRegisterBaby.setVisibility(View.GONE);
                        }
                    } else {
                        Toast.makeText(ProfileBabyActivity.this, "Error en la respuesta del servidor", Toast.LENGTH_SHORT).show();
                        Button btnRegisterBaby = findViewById(R.id.register_baby);
                        btnRegisterBaby.setVisibility(View.GONE);
                    }
                }

                @Override
                public void onFailure(Call<Baby> call, Throwable t) {
                    swipeRefreshLayout.setRefreshing(false); // Detener la animación
                    Log.e("API Error", "Error: " + t.getMessage());
                }
            });
        } else {
            swipeRefreshLayout.setRefreshing(false); // Detener la animación
            Toast.makeText(ProfileBabyActivity.this, "Tipo de usuario no reconocido o faltan datos", Toast.LENGTH_SHORT).show();
        }
    }


    private void updateBabyInfo(BabyResponse baby) {

        profileBabyNombre.setText(baby.getNombre() != null ? baby.getNombre()  : "Nombre completo no disponible");
        profileBabyApellido.setText(baby.getApellido() != null ? baby.getApellido()  : "Nombre completo no disponible");
        profileBabyFechaNacimiento.setText(formatFecha(baby.getFecha_nacimiento()));
        profileBabyGenero.setText(baby.getGenero() != 0 ? (baby.getGenero() == 1 ? "Mujer" : "Hombre") : "Género no disponible");
        profileBabyGrupoSanguineo.setText(baby.getGrupo_sanguineo() != null ? baby.getGrupo_sanguineo() : "Grupo sanguíneo no disponible");
        profileBabyAlergias.setText(baby.getAlergias() != null ? baby.getAlergias() : "Alergias no disponibles");
        profileBabyCondicionesMedicas.setText(baby.getCondiciones_medicas() != null ? baby.getCondiciones_medicas() : "Condiciones médicas no disponibles");
    }

    private String formatFecha(String fechaOriginal) {
        if (fechaOriginal == null || fechaOriginal.isEmpty()) {
            return "Fecha no disponible";
        }
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault());
            Date fecha = sdf.parse(fechaOriginal);
            SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            return fecha != null ? sdf2.format(fecha) : fechaOriginal;
        } catch (ParseException e) {
            e.printStackTrace();
            return fechaOriginal;
        }
    }
}