package com.example.babycare;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.NumberPicker;
import android.widget.Toast;

import com.example.babycare.Clases.ApiUser;
import com.example.babycare.Clases.BabyResponse;

import java.text.ParseException;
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

public class UpdateBabyActivity extends AppCompatActivity {

    private EditText editBabyNombre;
    private EditText editBabyApellido;
    private EditText editBabyFechaNacimiento;
    private EditText editBabyGenero;
    private EditText editBabyGrupoSanguineo;
    private EditText editBabyAlergias;
    private EditText editBabyCondicionesMedicas;
    private EditText editBabyClave;
    private DatePickerDialog datePickerDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_baby);

        // Inicializar vistas
        editBabyNombre = findViewById(R.id.edit_baby_nombre);
        editBabyApellido = findViewById(R.id.edit_baby_apellido);
        editBabyFechaNacimiento = findViewById(R.id.edit_baby_fecha_nacimiento);
        editBabyGenero = findViewById(R.id.edit_baby_genero);
        editBabyGrupoSanguineo = findViewById(R.id.edit_baby_grupo_sanguineo);
        editBabyAlergias = findViewById(R.id.edit_baby_alergias);
        editBabyCondicionesMedicas = findViewById(R.id.edit_baby_condiciones_medicas);
        editBabyClave = findViewById(R.id.edit_baby_clave);

        editBabyFechaNacimiento.setOnClickListener(v -> datePickerDialog.show());
        editBabyGenero.setOnClickListener(v -> showGenderPickerDialog());

        initDatePicker();

        // Obtener el objeto BabyResponse pasado a través del Intent
        BabyResponse baby = (BabyResponse) getIntent().getSerializableExtra("baby");
        if (baby != null) {
            editBabyNombre.setText(baby.getNombre());
            editBabyApellido.setText(baby.getApellido());
            editBabyFechaNacimiento.setText(formatDate(baby.getFecha_nacimiento())); // Ajustar formato de fecha
            editBabyGenero.setText(getGenderText(baby.getGenero())); // Mostrar texto descriptivo
            editBabyGenero.setTag(baby.getGenero()); // Guardar valor numérico en el Tag
            editBabyGrupoSanguineo.setText(baby.getGrupo_sanguineo());
            editBabyAlergias.setText(baby.getAlergias());
            editBabyCondicionesMedicas.setText(baby.getCondiciones_medicas());
            editBabyClave.setText(""); // Dejar el campo de clave vacío inicialmente
        }

        // Configurar botón de guardar cambios
        Button button = findViewById(R.id.button_guardar_cambios);
        button.setOnClickListener(view -> {
            String token = getToken();
            if (token != null && baby != null) {
                actualizarDatosBebe(token, baby.getId_bebes());
            }
        });
    }

    private void actualizarDatosBebe(String token, String babyId) {
        String nombre = editBabyNombre.getText().toString();
        String apellido = editBabyApellido.getText().toString();
        String fechaNacimiento = editBabyFechaNacimiento.getText().toString();
        Object generoTag = editBabyGenero.getTag();
        int genero = (generoTag != null) ? (int) generoTag : -1;
        String grupoSanguineo = editBabyGrupoSanguineo.getText().toString();
        String alergias = editBabyAlergias.getText().toString();
        String condicionesMedicas = editBabyCondicionesMedicas.getText().toString();
        String clave = editBabyClave.getText().toString();

        if (genero == -1) {
            Toast.makeText(this, "Por favor, selecciona un género válido.", Toast.LENGTH_SHORT).show();
            return;
        }


        // Validación de la clave del bebé
        String claveError = getPasswordErrors(clave);
        if (claveError != null) {
            Toast.makeText(this, claveError, Toast.LENGTH_LONG).show();
            return;
        }

        BabyResponse updatedBaby = new BabyResponse(nombre, apellido, fechaNacimiento, genero, grupoSanguineo, alergias, condicionesMedicas, clave);

        HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
        loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        OkHttpClient client = new OkHttpClient.Builder()
                .addInterceptor(loggingInterceptor)
                .build();

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://wozoj1yusj.execute-api.us-east-1.amazonaws.com")
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiUser apiUser = retrofit.create(ApiUser.class);

        Call<BabyResponse> call = apiUser.updateBabyInformation("$Bearer " + token, babyId, updatedBaby);
        call.enqueue(new Callback<BabyResponse>() {
            @Override
            public void onResponse(@NonNull Call<BabyResponse> call, @NonNull Response<BabyResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Toast.makeText(UpdateBabyActivity.this, "Datos actualizados exitosamente", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(UpdateBabyActivity.this, "Error en la respuesta del servidor", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<BabyResponse> call, Throwable t) {
                Log.e("API Error", "Error: " + t.getMessage());
            }
        });
    }

    private String getToken() {
        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE);
        return sharedPreferences.getString("token", null);
    }

    private void showGenderPickerDialog() {
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_number_picker, null);

        final NumberPicker numberPicker = dialogView.findViewById(R.id.dialog_number_picker);
        numberPicker.setMinValue(1);
        numberPicker.setMaxValue(2);

        final String[] descriptions = {"Mujer", "Hombre"};
        numberPicker.setDisplayedValues(descriptions);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Seleccionar Género")
                .setView(dialogView)
                .setPositiveButton("Aceptar", (dialog, which) -> {
                    int selectedValue = numberPicker.getValue();
                    editBabyGenero.setText(descriptions[selectedValue - 1]);
                    editBabyGenero.setTag(selectedValue);
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private void initDatePicker() {
        DatePickerDialog.OnDateSetListener dateSetListener = (datePicker, year, month, day) -> {
            month = month + 1;
            Calendar selectedDate = Calendar.getInstance();
            selectedDate.set(year, month - 1, day);
            editBabyFechaNacimiento.setText(formatDate(selectedDate));
        };

        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH);
        int day = cal.get(Calendar.DAY_OF_MONTH);
        int style = android.app.AlertDialog.THEME_HOLO_LIGHT;

        datePickerDialog = new DatePickerDialog(this, style, dateSetListener, year, month, day);


    }

    private String formatDate(String originalDate) {
        try {
            SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            return outputFormat.format(inputFormat.parse(originalDate));
        } catch (ParseException e) {
            e.printStackTrace();
            return originalDate;
        }
    }

    private String formatDate(Calendar calendar) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        return dateFormat.format(calendar.getTime());
    }

    private String getGenderText(int gender) {
        switch (gender) {
            case 1:
                return "Mujer";
            case 2:
                return "Hombre";
            default:
                return "Desconocido";
        }
    }

    private String getPasswordErrors(String password) {
        StringBuilder errors = new StringBuilder();
        if (password.length() < 8) {
            errors.append("La contraseña debe tener al menos 8 caracteres.\n");
        }
        if (!password.matches(".*[A-Z].*")) {
            errors.append("La contraseña debe tener al menos una letra mayúscula.\n");
        }
        if (!password.matches(".*[a-z].*")) {
            errors.append("La contraseña debe tener al menos una letra minúscula.\n");
        }
        if (!password.matches(".*\\d.*")) {
            errors.append("La contraseña debe tener al menos un número.\n");
        }
        if (!password.matches(".*[@$!%*?&].*")) {
            errors.append("La contraseña debe tener al menos un símbolo especial (@$!%*?&).\n");
        }
        return errors.length() > 0 ? errors.toString().trim() : null;
    }
}
