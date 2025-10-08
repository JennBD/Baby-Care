package com.example.babycare;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.example.babycare.Clases.ApiUser;
import com.example.babycare.Clases.LoginResponse;
import com.example.babycare.Clases.User;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ProfileActivity extends AppCompatActivity {

    private SwipeRefreshLayout swipeRefreshLayout;
    private TextView profileNombreApellidos, profileNombre, profileApellido,
            profileFechaNacimiento, profileNumeroTelefono, profileCorreoElectronico, profileTipoUsuario;
    private Button modificarInformacionButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);
        swipeRefreshLayout = findViewById(R.id.swipe_refresh);

        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                loadUserDataFromServer();
            }
        });

        // Inicializar vistas
        profileNombreApellidos = findViewById(R.id.profile_nombre_apellidos);
        profileNombre = findViewById(R.id.profile_nombre);
        profileApellido = findViewById(R.id.profile_apellidos);
        profileFechaNacimiento = findViewById(R.id.profile_fecha_nacimiento);
        profileNumeroTelefono = findViewById(R.id.profile_numero_telefono);
        profileCorreoElectronico = findViewById(R.id.profile_correo_electrónico);
        profileTipoUsuario = findViewById(R.id.profile_tipo_usuaro);
        modificarInformacionButton = findViewById(R.id.profile_modificar_informacion);

        // Cargar datos del usuario
        loadUserDataFromServer();

        // Configurar botón para modificar información
        modificarInformacionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ProfileActivity.this, EditProfileActivity.class);

                // Pasar datos mediante Intent
                intent.putExtra("tipo_usuario", profileTipoUsuario.getText().toString());
                intent.putExtra("nombre", profileNombre.getText().toString());
                intent.putExtra("apellido", profileApellido.getText().toString());
                intent.putExtra("fecha_nacimiento", profileFechaNacimiento.getText().toString());
                intent.putExtra("numero_telefono", profileNumeroTelefono.getText().toString());
                intent.putExtra("correo_electronico", profileCorreoElectronico.getText().toString());
                startActivity(intent);
            }
        });
    }

    private void loadUserDataFromServer() {
        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE);
        String token = sharedPreferences.getString("token", null);
        String userId = sharedPreferences.getString("userId", null);

        if (token == null || userId == null) {
            Toast.makeText(this, "Token o ID de usuario no disponible", Toast.LENGTH_SHORT).show();
            return;
        }

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://4363s7ige1.execute-api.us-east-1.amazonaws.com")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiUser apiUser = retrofit.create(ApiUser.class);

        Call<LoginResponse> call = apiUser.getUserInformation("Bearer " + token, userId);
        call.enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                swipeRefreshLayout.setRefreshing(false);
                if (response.isSuccessful() && response.body() != null) {
                    List<User> userList = response.body().getMessage();
                    if (!userList.isEmpty()) {
                        User user = userList.get(0);

                        // Formatear fecha de nacimiento
                        String fechaNacimientoFormateada = formatFecha(user.getFecha_nacimiento());

                        // Actualizar la interfaz de usuario con los datos del usuario
                        profileNombreApellidos.setText(user.getNombre() + " " + user.getApellido());
                        profileTipoUsuario.setText(String.valueOf(user.getTipo_usuario()));
                        profileNombre.setText(user.getNombre());
                        profileApellido.setText(user.getApellido());
                        profileFechaNacimiento.setText(fechaNacimientoFormateada);
                        profileNumeroTelefono.setText(user.getNumero_telefono());
                        profileCorreoElectronico.setText(user.getCorreo_electronico());

                        // Guardar datos en SharedPreferences
                        saveUserDataToPreferences(user);
                    }
                } else {
                    Toast.makeText(ProfileActivity.this, "Error al obtener los datos del usuario", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                swipeRefreshLayout.setRefreshing(false);
                Toast.makeText(ProfileActivity.this, "Error de conexión: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void saveUserDataToPreferences(User user) {
        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putInt("tipo_usuario", user.getTipo_usuario());
        editor.putString("nombre", user.getNombre());
        editor.putString("apellido", user.getApellido());
        editor.putString("fecha_nacimiento", user.getFecha_nacimiento());
        editor.putString("numero_telefono", user.getNumero_telefono());
        editor.putString("correo_electronico", user.getCorreo_electronico());
        editor.apply();
    }

    private String formatFecha(String fechaOriginal) {
        try {
            SimpleDateFormat formatoEntrada = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault());
            SimpleDateFormat formatoSalida = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            Date fecha = formatoEntrada.parse(fechaOriginal);
            return fecha != null ? formatoSalida.format(fecha) : fechaOriginal;
        } catch (ParseException e) {
            e.printStackTrace();
            return fechaOriginal; // En caso de error, devolver la fecha original
        }
    }
}
