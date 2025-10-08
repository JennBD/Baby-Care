package com.example.babycare;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import retrofit2.Call;

import com.example.babycare.Clases.ApiUser;
import com.example.babycare.Clases.LoginResponse;
import com.google.android.material.textfield.TextInputEditText;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class LoginActivity extends AppCompatActivity {

    TextInputEditText loginCorreoElectronico, loginContrasena;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        loginCorreoElectronico = findViewById(R.id.login_correo_electronico);
        loginContrasena = findViewById(R.id.login_contrasena);

        Button login_btn = findViewById(R.id.login_btn);
        login_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String correo_electronico = loginCorreoElectronico.getText().toString().trim();
                String contrasena = loginContrasena.getText().toString().trim();

                // Configurar el interceptor de logging para Retrofit
                HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
                logging.setLevel(HttpLoggingInterceptor.Level.BODY);

                // Crear un cliente OkHttpClient con el interceptor de logging
                OkHttpClient.Builder httpClient = new OkHttpClient.Builder();
                httpClient.addInterceptor(logging);

                // Crear la instancia de Retrofit
                Retrofit retrofit = new Retrofit.Builder()
                        .baseUrl("https://4363s7ige1.execute-api.us-east-1.amazonaws.com")
                        .addConverterFactory(GsonConverterFactory.create())
                        .client(httpClient.build())
                        .build();

                // Crear una instancia de la interfaz ApiUser
                ApiUser apiUser = retrofit.create(ApiUser.class);

                // Llamar al método LOGIN_CALL de la interfaz ApiUser
                Call<LoginResponse> call = apiUser.LOGIN_CALL(correo_electronico, contrasena);
                call.enqueue(new Callback<LoginResponse>() {
                    @Override
                    public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                        if (response.isSuccessful() && response.body() != null && response.body().isSuccessful()) {
                            String token = response.body().getToken();
                            // Guardar el token en SharedPreferences
                            SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE);
                            SharedPreferences.Editor editor = sharedPreferences.edit();
                            editor.putString("token", token);
                            editor.apply();

                            String userId = response.body().getMessage().get(0).get_id();
                            editor.putString("userId", userId);
                            editor.apply();



                            int tipoUsuario = response.body().getMessage().get(0).getTipo_usuario();
                            editor.putInt("tipo_usuario", tipoUsuario); // Guardar el tipo_usuario como int
                            editor.apply();

                            // Redirigir a la actividad correspondiente según el tipo de usuario
                            Intent intent;
                            if (tipoUsuario == 1) {
                                intent = new Intent(LoginActivity.this, HomeActivity.class);
                            } else if (tipoUsuario == 2) {
                                intent = new Intent(LoginActivity.this, LoginCaregiverActivity.class);
                            } else {
                                // Opcional: manejar casos no esperados
                                Toast.makeText(LoginActivity.this, "Tipo de usuario desconocido", Toast.LENGTH_SHORT).show();
                                return;
                            }
                            startActivity(intent);

                            Toast.makeText(LoginActivity.this, "Bienvenido", Toast.LENGTH_SHORT).show();
                        } else {
                            // Mostrar un mensaje de error si la respuesta no es exitosa
                            Toast.makeText(LoginActivity.this, "Error al iniciar sesión", Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<LoginResponse> call, Throwable t) {
                        // Mostrar un mensaje de error si la llamada falla
                        Toast.makeText(LoginActivity.this, "Hubo un error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }
}