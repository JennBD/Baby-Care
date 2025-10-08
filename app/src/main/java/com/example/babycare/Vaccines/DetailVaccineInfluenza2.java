package com.example.babycare;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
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
import com.example.babycare.Clases.Vaccination;
import com.example.babycare.Clases.VaccinationResponse;
import com.example.babycare.Vaccines.RegisterVaccineBCG;
import com.example.babycare.Vaccines.RegisterVaccineHepatitis1;
import com.example.babycare.Vaccines.RegisterVaccineInfluenza2;
import com.example.babycare.Vaccines.RegisterVaccineNeumococo1;
import com.example.babycare.Vaccines.RegisterVaccinePentavalente1;
import com.example.babycare.Vaccines.UpdateVaccineBCG;
import com.example.babycare.Vaccines.UpdateVaccineHepatitis1;
import com.example.babycare.Vaccines.UpdateVaccineInfluenza2;
import com.example.babycare.Vaccines.UpdateVaccineNeumococo1;
import com.example.babycare.Vaccines.UpdateVaccinePentavalente1;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import java.io.IOException;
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

public class DetailVaccineInfluenza2 extends AppCompatActivity {

    private TextView edadVacunaBCG;
    private TextView fechaVacunaBCG;
    private TextView lugarInyeccionVacunaBCG;
    private TextView lugarVacunaBCG;
    private TextView notasVacunaBCG;
    private SwipeRefreshLayout swipeRefreshLayout; // Añadido SwipeRefreshLayout
    private Vaccination currentVaccination;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_vaccine_influenza2);

        // Inicializar vistas
        edadVacunaBCG = findViewById(R.id.edad_vacuna_bcg);
        fechaVacunaBCG = findViewById(R.id.fecha_vacuna_bcg);
        lugarInyeccionVacunaBCG = findViewById(R.id.lugar_inyeccion_vacuna_bcg);
        lugarVacunaBCG = findViewById(R.id.lugar_vacuna_bcg);
        notasVacunaBCG = findViewById(R.id.notas_vacuna_bcg);
        swipeRefreshLayout = findViewById(R.id.swipe_refresh_layout); // Inicializar SwipeRefreshLayout


        // Configurar el listener para el refresco
        swipeRefreshLayout.setOnRefreshListener(() -> {
            fetchVaccinationData(); // Recargar datos
        });

        fetchVaccinationData(); // Llamar inicialmente para cargar datos

        // Configurar botón para modificar información

    }

    private void fetchVaccinationData() {
        // Obtener el token y userId de SharedPreferences
        Button registrarVacuna = findViewById(R.id.register_vaccine_bcg_button);
        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE);
        String token = sharedPreferences.getString("token", null);
        String userId = sharedPreferences.getString("userId", null);
        int tipoUsuario = sharedPreferences.getInt("tipo_usuario", -1);
        String babyId = sharedPreferences.getString("babyId", null); // Obtener babyId para tipoUsuario 2


        Button modificarInformacionButton = findViewById(R.id.modificar_informacion_vacuna_bcg);
        modificarInformacionButton.setOnClickListener(view -> {

            String idVacuna = sharedPreferences.getString("vaccine_id", null);

            if (currentVaccination != null) {
                Intent intent = new Intent(DetailVaccineInfluenza2.this, UpdateVaccineInfluenza2.class);
                intent.putExtra("edad_vacuna", currentVaccination.getEdad_vacuna());
                intent.putExtra("fecha", currentVaccination.getFecha());
                intent.putExtra("lugar_inyeccion", String.valueOf(currentVaccination.getLugar_inyeccion()));
                intent.putExtra("lugar", currentVaccination.getLugar());
                intent.putExtra("notas", currentVaccination.getNotas());
                intent.putExtra("vaccine_id", idVacuna); // Agregar el ID como extra
                startActivity(intent);
            } else {
                Toast.makeText(DetailVaccineInfluenza2.this, "Datos de vacunación no disponibles", Toast.LENGTH_SHORT).show();
            }
        });

        registrarVacuna.setOnClickListener(v -> {
            Intent intent = new Intent(DetailVaccineInfluenza2.this, RegisterVaccineInfluenza2.class);
            startActivity(intent);
        });

        if (token == null || userId == null || token.isEmpty() || userId.isEmpty()) {
            Toast.makeText(this, "Token o UserId no disponible", Toast.LENGTH_SHORT).show();
            Log.e("Token/UserId Error", "El token o userId no está disponible en SharedPreferences");
            swipeRefreshLayout.setRefreshing(false); // Detener refresco
            return;
        }

        // Configurar interceptor para el logging HTTP
        HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
        loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        OkHttpClient client = new OkHttpClient.Builder()
                .addInterceptor(loggingInterceptor)
                .build();

        // Crear una instancia de la interfaz ApiUser
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://poqrqdwh5j.execute-api.us-east-1.amazonaws.com")
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiUser apiUser = retrofit.create(ApiUser.class);

        int tipoVacuna = 6; // Ajusta según sea necesario
        int dosis = 2; // Ajusta según sea necesario

        if (tipoUsuario == 1 && userId != null) {

            modificarInformacionButton.setVisibility(View.VISIBLE);
            // Llamada al endpoint para tipoUsuario = 1
            Call<VaccinationResponse> call = apiUser.showVaccination("Bearer " + token, userId, tipoVacuna, dosis);
            call.enqueue(new Callback<VaccinationResponse>() {
                @Override
                public void onResponse(@NonNull Call<VaccinationResponse> call, @NonNull Response<VaccinationResponse> response) {
                    swipeRefreshLayout.setRefreshing(false); // Detener refresco
                    if (response.isSuccessful() && response.body() != null) {
                        VaccinationResponse vaccinationResponse = response.body();
                        if (vaccinationResponse.isSuccess()) {
                            List<Vaccination> vaccinationList = vaccinationResponse.getData();
                            if (vaccinationList != null && !vaccinationList.isEmpty()) {
                                registrarVacuna.setVisibility(View.GONE);
                                currentVaccination = vaccinationList.get(0);
                                updateVaccinationInfo(currentVaccination);

                                // Guardar el _id en SharedPreferences
                                SharedPreferences.Editor editor = sharedPreferences.edit();
                                editor.putString("vaccine_id", currentVaccination.get_id());
                                editor.apply();

                                Log.d("Debug", "ID de vacuna guardado en SharedPreferences: " + currentVaccination.get_id());
                            } else {
                                Toast.makeText(DetailVaccineInfluenza2.this, "No se encontraron datos de vacunación", Toast.LENGTH_SHORT).show();
                                modificarInformacionButton.setVisibility(View.GONE);
                                registrarVacuna.setVisibility(View.VISIBLE);
                            }
                        }
                    } else {
                        Log.e("API Error", "Error en la respuesta");
                    }
                }

                @Override
                public void onFailure(Call<VaccinationResponse> call, Throwable t) {
                    swipeRefreshLayout.setRefreshing(false); // Detener refresco
                    Log.e("API Error", "Error en la llamada a la API: " + t.getMessage());
                    Toast.makeText(DetailVaccineInfluenza2.this, "Error de conexión", Toast.LENGTH_SHORT).show();
                }


            });
        } else if (tipoUsuario == 2 && userId != null && babyId != null) {
            modificarInformacionButton.setVisibility(View.GONE);
            registrarVacuna.setVisibility(View.GONE);
            // Llamada al endpoint para tipoUsuario = 2
            Call<VaccinationResponse> call = apiUser.showVaccinationForCaregiver("Bearer " + token, userId, babyId, tipoVacuna, dosis);
            call.enqueue(new Callback<VaccinationResponse>() {
                @Override
                public void onResponse(@NonNull Call<VaccinationResponse> call, @NonNull Response<VaccinationResponse> response) {
                    swipeRefreshLayout.setRefreshing(false); // Detener refresco
                    if (response.isSuccessful() && response.body() != null) {
                        VaccinationResponse vaccinationResponse = response.body();
                        if (vaccinationResponse.isSuccess()) {
                            List<Vaccination> vaccinationList = vaccinationResponse.getData();
                            if (vaccinationList != null && !vaccinationList.isEmpty()) {
                                registrarVacuna.setVisibility(View.GONE);
                                currentVaccination = vaccinationList.get(0);
                                updateVaccinationInfo(currentVaccination);

                                // Guardar el _id en SharedPreferences
                                SharedPreferences.Editor editor = sharedPreferences.edit();
                                editor.putString("vaccine_id", currentVaccination.get_id());
                                editor.apply();

                                Log.d("Debug", "ID de vacuna guardado en SharedPreferences: " + currentVaccination.get_id());
                            } else {
                                Toast.makeText(DetailVaccineInfluenza2.this, "No se encontraron datos de vacunación", Toast.LENGTH_SHORT).show();
                                registrarVacuna.setVisibility(View.GONE);
                            }
                        }
                    } else {
                        Log.e("API Error", "Error en la respuesta");
                    }
                }

                @Override
                public void onFailure(Call<VaccinationResponse> call, Throwable t) {
                    swipeRefreshLayout.setRefreshing(false); // Detener refresco
                    Log.e("API Error", "Error en la llamada a la API: " + t.getMessage());
                    Toast.makeText(DetailVaccineInfluenza2.this, "Error de conexión", Toast.LENGTH_SHORT).show();
                }
            });
        } else {
            Toast.makeText(this, "Tipo de usuario no válido o faltan datos requeridos", Toast.LENGTH_SHORT).show();
            swipeRefreshLayout.setRefreshing(false); // Detener refresco
        }
    }

    private void handleApiResponse(Response<VaccinationResponse> response) {
        swipeRefreshLayout.setRefreshing(false); // Detener refresco
        if (response.isSuccessful() && response.body() != null) {
            VaccinationResponse vaccinationResponse = response.body();
            if (vaccinationResponse.isSuccess()) {
                List<Vaccination> vaccinationList = vaccinationResponse.getData();
                if (vaccinationList != null && !vaccinationList.isEmpty()) {
                    currentVaccination = vaccinationList.get(0);
                    updateVaccinationInfo(currentVaccination);
                } else {
                    Toast.makeText(DetailVaccineInfluenza2.this, "No se encontraron datos de vacunación", Toast.LENGTH_SHORT).show();
                }
            }
        } else {
            Log.e("API Error", "Error en la respuesta");
        }
    }

    private void handleApiFailure(Throwable t) {
        swipeRefreshLayout.setRefreshing(false); // Detener refresco
        Log.e("API Error", "Error en la llamada a la API: " + t.getMessage());
        Toast.makeText(DetailVaccineInfluenza2.this, "Error de conexión", Toast.LENGTH_SHORT).show();
    }



    private void updateVaccinationInfo(Vaccination vaccination) {
        edadVacunaBCG.setText(vaccination.getEdad_vacuna() != null ? vaccination.getEdad_vacuna() : "Edad no disponible");
        fechaVacunaBCG.setText(formatFecha(vaccination.getFecha()));
        lugarInyeccionVacunaBCG.setText(String.valueOf(vaccination.getLugar_inyeccion()));
        lugarVacunaBCG.setText(vaccination.getLugar() != null ? vaccination.getLugar() : "Lugar de la vacuna no disponible");
        notasVacunaBCG.setText(vaccination.getNotas() != null ? vaccination.getNotas() : "Notas no disponibles");

        if (lugarInyeccionVacunaBCG != null) {
            switch (vaccination.getLugar_inyeccion()) {
                case 1:
                    lugarInyeccionVacunaBCG.setText("Brazo Izquierdo");
                    break;
                case 2:
                    lugarInyeccionVacunaBCG.setText("Brazo Derecho");
                    break;
                default:
                    lugarInyeccionVacunaBCG.setText("Lugar no especificado");
                    break;
            }
        } else {
            lugarInyeccionVacunaBCG.setText("Lugar de inyección no disponible");
        }
    }

    private String formatFecha(String fechaOriginal) {
        if (fechaOriginal == null || fechaOriginal.isEmpty()) {
            return "Fecha no disponible";
        }
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault());
            Date fecha = sdf.parse(fechaOriginal);
            SimpleDateFormat sdf2 = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault());
            return fecha != null ? sdf2.format(fecha) : fechaOriginal;
        } catch (ParseException e) {
            Log.e("Format Fecha", "Error al formatear la fecha: " + e.getMessage());
            return fechaOriginal;
        }
    }
}
