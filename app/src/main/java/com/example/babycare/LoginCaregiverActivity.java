package com.example.babycare;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.babycare.Clases.ApiUser;
import com.example.babycare.Clases.Caregiver;
import com.example.babycare.Clases.CaregiverResponse;
import com.example.babycare.Clases.GrowthRegister;
import com.google.android.material.textfield.TextInputEditText;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class LoginCaregiverActivity extends AppCompatActivity {

    TextInputEditText loginCaregiverCorreoElectronico, loginCaregiverClaveBebe;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_caregiver);

        loginCaregiverCorreoElectronico = findViewById(R.id.login_caregiver_correo_electronico);
        loginCaregiverClaveBebe = findViewById(R.id.login_caregiver_clave_bebe);

        Button login_btn = findViewById(R.id.login_caregiver_btn);
        login_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE);
                String token = sharedPreferences.getString("token", null);
                String userId = sharedPreferences.getString("userId", null);

                String correo_electronico = loginCaregiverCorreoElectronico.getText().toString().trim();
                String contrasena = loginCaregiverClaveBebe.getText().toString().trim();

                Caregiver caregiver = new Caregiver(correo_electronico, contrasena);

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
                Call<CaregiverResponse> call = apiUser.showBabyIdForCaregiver("Bearer " + token, userId, caregiver);
                call.enqueue(new Callback<CaregiverResponse>() {
                    @Override
                    public void onResponse(Call<CaregiverResponse> call, Response<CaregiverResponse> response) {
                        if (response.isSuccessful() && response.body() != null && response.body().isSuccessful()) {

                            // Guardar el token en SharedPreferences
                            SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE);
                            SharedPreferences.Editor editor = sharedPreferences.edit();



                            //String babyId = response.body().getMessage().get(0).get_id();
                            String babyId = response.body().getMessage().getId_bebe();
                            editor.putString("babyId", babyId);
                            editor.apply();



                            // Iniciar la actividad HomeActivity
                            Intent intent = new Intent(LoginCaregiverActivity.this, HomeActivity.class);
                            startActivity(intent);

                            Toast.makeText(LoginCaregiverActivity.this, "Bienvenido", Toast.LENGTH_SHORT).show();
                        } else {
                            // Mostrar un mensaje de error si la respuesta no es exitosa
                            Toast.makeText(LoginCaregiverActivity.this, "Error al iniciar sesión", Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<CaregiverResponse> call, Throwable t) {
                        // Mostrar un mensaje de error si la llamada falla
                        Toast.makeText(LoginCaregiverActivity.this, "Hubo un error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }
}