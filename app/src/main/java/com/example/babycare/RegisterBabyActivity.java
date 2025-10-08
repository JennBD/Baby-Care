package com.example.babycare;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.NumberPicker;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.babycare.Clases.ApiUser;
import com.example.babycare.Clases.BabyResponse;
import com.google.android.material.textfield.TextInputEditText;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RegisterBabyActivity extends AppCompatActivity {

    private TextInputEditText nombreEditText, apellidoEditText, fechaNacimientoEditText, generoEditText,
            grupoSanguineoEditText, alergiasEditText, condicionesMedicasEditText, claveEditText;
    private Button btnRegistrar;
    private DatePickerDialog datePickerDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register_baby);

        initDatePicker();
        // Inicialización
        nombreEditText = findViewById(R.id.nombre_bebe);
        apellidoEditText = findViewById(R.id.apellido_bebe);
        fechaNacimientoEditText = findViewById(R.id.fecha_nacimiento_bebe);
        generoEditText = findViewById(R.id.genero_bebe);
        grupoSanguineoEditText = findViewById(R.id.grupo_sanguineo);
        alergiasEditText = findViewById(R.id.alergias_bebe);
        condicionesMedicasEditText = findViewById(R.id.condiciones_medicas_bebe);
        claveEditText = findViewById(R.id.clave_bebe);
        btnRegistrar = findViewById(R.id.btn_registrar_bebe);


        generoEditText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showNumberPickerDialog();
            }
        });

        btnRegistrar.setOnClickListener(v -> registerBaby());
    }

    private void registerBaby() {
        String nombre = nombreEditText.getText().toString().trim();
        String apellido = apellidoEditText.getText().toString().trim();
        String fechaNacimiento = fechaNacimientoEditText.getText().toString().trim();
        //int genero = Integer.parseInt(generoEditText.getText().toString().trim());
        String generoTexto = generoEditText.getText().toString().trim();
        int genero = generoTexto.equals("Mujer") ? 1 : 2;
        String grupoSanguineo = grupoSanguineoEditText.getText().toString().trim();
        String alergias = alergiasEditText.getText().toString().trim();
        String condicionesMedicas = condicionesMedicasEditText.getText().toString().trim();
        String claveBebe = claveEditText.getText().toString().trim();

        // Validación de campos
        if (nombre.isEmpty() || apellido.isEmpty() || fechaNacimiento.isEmpty() || grupoSanguineo.isEmpty() || claveBebe.isEmpty()) {
            Toast.makeText(this, "Por favor, completa todos los campos obligatorios.", Toast.LENGTH_SHORT).show();
            return;
        }


        // Validación de la clave del bebé
        String claveError = getPasswordErrors(claveBebe);
        if (claveError != null) {
            Toast.makeText(this, claveError, Toast.LENGTH_LONG).show();
            return;
        }

        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
        String token = sharedPreferences.getString("token", null);
        String userId = sharedPreferences.getString("userId", null);

        if (token == null || userId == null) {
            Toast.makeText(this, "Falta el token o userId.", Toast.LENGTH_SHORT).show();
            return;
        }

        BabyResponse baby = new BabyResponse(nombre, apellido, fechaNacimiento, genero, grupoSanguineo, alergias, condicionesMedicas, claveBebe);

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://wozoj1yusj.execute-api.us-east-1.amazonaws.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiUser apiService = retrofit.create(ApiUser.class);

        Call<BabyResponse> call = apiService.registerBaby("Bearer " + token, userId, baby);
        call.enqueue(new Callback<BabyResponse>() {
            @Override
            public void onResponse(@NonNull Call<BabyResponse> call, @NonNull Response<BabyResponse> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(RegisterBabyActivity.this, "Bebé registrado con éxito.", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(RegisterBabyActivity.this, "Error: " + response.code(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<BabyResponse> call, @NonNull Throwable t) {
                Toast.makeText(RegisterBabyActivity.this, "Error de conexión: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showNumberPickerDialog() {
        // Crear el layout para el NumberPicker
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_number_picker, null);

        final NumberPicker numberPicker = dialogView.findViewById(R.id.dialog_number_picker);
        numberPicker.setMinValue(1);
        numberPicker.setMaxValue(2);

        // Configurar las descripciones
        final String[] descriptions = {"Mujer", "Hombre"};
        numberPicker.setDisplayedValues(descriptions);

        int style = AlertDialog.THEME_HOLO_LIGHT;
        // Crear el diálogo
        AlertDialog.Builder builder = new AlertDialog.Builder(this, style);
        builder.setTitle("Seleccionar rol")
                .setView(dialogView)
                .setPositiveButton("Aceptar", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        int selectedValue = numberPicker.getValue();
                        //generoEditText.setText(String.valueOf(selectedValue));
                        generoEditText.setText(descriptions[selectedValue - 1]);
                    }
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }


    private void initDatePicker() {
        DatePickerDialog.OnDateSetListener dateSetListener = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker datePicker, int year, int month, int day) {
                // Ajustar el valor del mes restando 1
                month = month + 1;
                Calendar selectedDate = Calendar.getInstance();
                selectedDate.set(year, month - 1, day); // Restar 1 al mes
                fechaNacimientoEditText.setText(formatDate(selectedDate));
            }
        };

        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH);
        int day = cal.get(Calendar.DAY_OF_MONTH);
        int style = AlertDialog.THEME_HOLO_LIGHT;

        datePickerDialog = new DatePickerDialog(this, style, dateSetListener, year, month, day);
    }


    private String formatDate(Calendar calendar) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        return dateFormat.format(calendar.getTime());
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

    public void openDatePicker(View view) {
        datePickerDialog.show();
    }
}
