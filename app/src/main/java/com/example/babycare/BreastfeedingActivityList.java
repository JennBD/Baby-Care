package com.example.babycare;

import android.app.DatePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.RelativeLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.babycare.Clases.ApiUser;
import com.example.babycare.Clases.LactationData;
import com.example.babycare.Clases.LactationResponse;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class BreastfeedingActivityList extends AppCompatActivity {

    private RecyclerView recyclerView;
    private BreastfeedingListAdapter adapter;
    private TextInputEditText searchFilterEditText;
    private List<LactationData> originalList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_breastfeeding_list);

        // Inicializar vistas
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        TextInputLayout searchFilter = findViewById(R.id.searchFilter);
        searchFilterEditText = (TextInputEditText) searchFilter.getEditText();
        assert searchFilterEditText != null;
        searchFilterEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // No necesitas hacer nada aquí
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // Si el campo de texto está vacío, restablece la lista original
                if (s.toString().isEmpty()) {
                    adapter.updateData(originalList);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                // No necesitas hacer nada aquí
            }
        });


        // Obtener el tipo de usuario, token, userId y babyId desde SharedPreferences
        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE);
        String token = sharedPreferences.getString("token", null);
        String userId = sharedPreferences.getString("userId", null);
        int tipoUsuario = sharedPreferences.getInt("tipo_usuario", -1); // -1 como valor por defecto si no existe
        String babyId = sharedPreferences.getString("babyId", null);

// Configurar Retrofit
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

        // Verificar tipoUsuario
        if (tipoUsuario == 1) {
            // Llamar a la API para obtener los datos de lactancia del usuario
            Call<LactationResponse> call = apiUser.getLactationData("Bearer " + token, userId);
            call.enqueue(new Callback<LactationResponse>() {
                @Override
                public void onResponse(@NonNull Call<LactationResponse> call, @NonNull Response<LactationResponse> response) {
                    if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                        List<LactationData> breastfeedingList = response.body().getData();
                        if (breastfeedingList != null && !breastfeedingList.isEmpty()) {
                            originalList = breastfeedingList;
                            adapter = new BreastfeedingListAdapter(breastfeedingList, BreastfeedingActivityList.this);
                            recyclerView.setAdapter(adapter);
                        } else {
                            Toast.makeText(BreastfeedingActivityList.this, "No se encontraron registros de lactancia", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(BreastfeedingActivityList.this, "Error en la respuesta del servidor", Toast.LENGTH_SHORT).show();
                    }

                }

                @Override
                public void onFailure(Call<LactationResponse> call, Throwable t) {
                    Log.e("API Error", "Error: " + t.getMessage());
                }
            });
        } else if (tipoUsuario == 2) {
            // Llamar a la API para obtener los datos de lactancia para el cuidador
            Call<LactationResponse> call = apiUser.showLactationDataForCaregiver("Bearer " + token, userId, babyId);
            call.enqueue(new Callback<LactationResponse>() {
                @Override
                public void onResponse(@NonNull Call<LactationResponse> call, @NonNull Response<LactationResponse> response) {
                    if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                        List<LactationData> breastfeedingList = response.body().getData();
                        if (breastfeedingList != null && !breastfeedingList.isEmpty()) {
                            originalList = breastfeedingList;
                            adapter = new BreastfeedingListAdapter(breastfeedingList, BreastfeedingActivityList.this);
                            recyclerView.setAdapter(adapter);
                        } else {
                            Toast.makeText(BreastfeedingActivityList.this, "No se encontraron registros de lactancia", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(BreastfeedingActivityList.this, "Error en la respuesta del servidor", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<LactationResponse> call, Throwable t) {
                    Log.e("API Error", "Error: " + t.getMessage());
                }
            });
        }



        Button addButton = findViewById(R.id.addButton);
        RecyclerView recyclerView = findViewById(R.id.recyclerView);

        if (tipoUsuario == 2) {
            // Ocultar el botón si el tipo de usuario es 2
            addButton.setVisibility(View.GONE);

            // Ajustar el RecyclerView para ocupar todo el espacio
            RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) recyclerView.getLayoutParams();
            params.addRule(RelativeLayout.ALIGN_PARENT_BOTTOM); // Anclar el RecyclerView al fondo del diseño
            recyclerView.setLayoutParams(params);
        } else {
            // Mostrar el botón si el tipo de usuario no es 2
            addButton.setVisibility(View.VISIBLE);

            // Configurar el clic del botón solo si es visible
            addButton.setOnClickListener(view -> {
                Intent intent = new Intent(BreastfeedingActivityList.this, RegisterBreastfeedingActivity.class);
                startActivity(intent);
            });
        }





        // Configurar el filtro de búsqueda
        searchFilterEditText.setOnClickListener(v -> openDatePicker());
    }

    private void openDatePicker() {
        final Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year1, monthOfYear, dayOfMonth) -> {
                    String selectedDate = year1 + "-" + (monthOfYear + 1) + "-" + dayOfMonth;
                    searchFilterEditText.setText(selectedDate);
                    filterListByDate(selectedDate);
                }, year, month, day);
        datePickerDialog.show();
    }


    private void filterListByDate(String date) {
        // Normalizar la fecha ingresada para que tenga ceros iniciales si es necesario
        if (date.isEmpty()) {
            // Si la fecha está vacía, mostrar la lista original
            adapter.updateData(originalList);
            return;
        }

        String normalizedDate = normalizeDate(date);
        List<LactationData> filteredList = new ArrayList<>();
        for (LactationData record : originalList) {
            String recordDate = record.getFecha().substring(0, 10);
            if (recordDate.equals(normalizedDate)) {
                filteredList.add(record);
            }
        }

        // Actualizar el adaptador con la lista filtrada
        adapter.updateData(filteredList);
    }

    private String normalizeDate(String date) {
        // Asumiendo que date es "2024-3-22" o "2024-03-2", transformarlo a "2024-03-22"
        String[] parts = date.split("-");
        String year = parts[0];
        String month = parts[1].length() == 1 ? "0" + parts[1] : parts[1];
        String day = parts[2].length() == 1 ? "0" + parts[2] : parts[2];
        return year + "-" + month + "-" + day;
    }

}
