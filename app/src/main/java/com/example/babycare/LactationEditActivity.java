package com.example.babycare;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.NumberPicker;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.babycare.Clases.ApiUser;
import com.example.babycare.Clases.LactationData;
import com.example.babycare.Clases.LactationUpdate;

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

public class LactationEditActivity extends AppCompatActivity {
    private EditText etNombre, etFecha, etHoraInicio, etHoraFin, etSeno, etNotas;
    private DatePickerDialog datePickerDialog;
    private Button btnGuardarCambios;
    LactationData record;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lactation_edit);

        // Inicializar vistas
        etNombre = findViewById(R.id.lactation_edit_activity_nombre);
        etFecha = findViewById(R.id.lactation_edit_activity_fecha);
        etHoraInicio = findViewById(R.id.lactation_edit_activity_horaInicio);
        etHoraFin = findViewById(R.id.lactation_edit_activity_horaFin);
        etSeno = findViewById(R.id.lactation_edit_activity_seno);
        etNotas = findViewById(R.id.lactation_edit_activity_notas);
        btnGuardarCambios = findViewById(R.id.lactation_edit_activity_guardarCambios);


        initDatePicker();
        etFecha.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                datePickerDialog.show();
            }
        });


        etSeno.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                breastfeedingPickerDialog();
            }
        });


        // Obtener los datos actuales desde la actividad anterior
        Intent intent = getIntent();
        LactationData record = (LactationData) intent.getSerializableExtra("lactation_data");

        // Mostrar los datos actuales en los campos de edición
        if (record != null) {
            etNombre.setText(record.getNombre());
            //etFecha.setText(record.getFecha());
            etFecha.setText(formatDateToDisplay(record.getFecha()));
            etHoraInicio.setText(record.getHora_inicio());
            etHoraFin.setText(record.getHora_fin());
            etSeno.setText(getSenoDescription(record.getSeno()));
            //etSeno.setText(String.valueOf(record.getSeno()));
            etNotas.setText(record.getNotas());
        } else {
            // Manejar el caso donde lactationData es nulo
            Toast.makeText(this, "Error: Datos de lactancia no recibidos.", Toast.LENGTH_SHORT).show();
            finish(); // Cierra la actividad si no hay datos
        }

        // Configurar el botón para guardar los cambios
        btnGuardarCambios.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d("LactationEdit", "Recibido LactationData: " + record.toString());
                // Obtener los datos del formulario
                String nombre = etNombre.getText().toString().trim();
                String fecha = etFecha.getText().toString().trim();
                String horaInicio = etHoraInicio.getText().toString().trim();
                String horaFin = etHoraFin.getText().toString().trim();
                String notas = etNotas.getText().toString().trim();
                Integer seno = (Integer) etSeno.getTag();
                if (seno == null) {
                    Toast.makeText(LactationEditActivity.this, "Por favor selecciona un seno.", Toast.LENGTH_SHORT).show();

                    return;
                }

                // Validar que todos los campos estén completos
                if (!TextUtils.isEmpty(nombre) && !TextUtils.isEmpty(fecha) && !TextUtils.isEmpty(horaInicio) && !TextUtils.isEmpty(horaFin)
                        && !TextUtils.isEmpty(notas)) {
                    LactationUpdate lactationUpdate = new LactationUpdate(
                            record.get_id(), // ID de lactancia
                            nombre,
                            fecha,
                            horaInicio,
                            horaFin,
                            seno,
                            notas
                    );



                    // Configurar interceptor para el logging HTTP
                    HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
                    loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
                    OkHttpClient client = new OkHttpClient.Builder()
                            .addInterceptor(loggingInterceptor)
                            .build();

                    // Crear una instancia de Retrofit
                    Retrofit retrofit = new Retrofit.Builder()
                            .baseUrl("https://d4cbj7f7if.execute-api.us-east-1.amazonaws.com")
                            .client(client)
                            .addConverterFactory(GsonConverterFactory.create())
                            .build();

                    // Obtener el token y userId de SharedPreferences
                    SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE);
                    String token = sharedPreferences.getString("token", null);
                    String userId = sharedPreferences.getString("userId", null);

                    // Crear una instancia de la interfaz ApiUser
                    ApiUser apiUser = retrofit.create(ApiUser.class);

                    // Realizar la llamada a la API para actualizar los datos de lactancia
                    Call<Void> call = apiUser.updateLactationData("Bearer " + token, userId, lactationUpdate);
                    call.enqueue(new Callback<Void>() {
                        @Override
                        public void onResponse(Call<Void> call, Response<Void> response) {
                            if (response.isSuccessful()) {
                                Toast.makeText(LactationEditActivity.this, "Registro actualizado correctamente", Toast.LENGTH_SHORT).show();
                                finish(); // Cierra la actividad y regresa a la anterior
                            } else {
                                Toast.makeText(LactationEditActivity.this, "Error al actualizar el registro", Toast.LENGTH_SHORT).show();
                            }
                        }

                        @Override
                        public void onFailure(Call<Void> call, Throwable t) {
                            Toast.makeText(LactationEditActivity.this, "Error de conexión", Toast.LENGTH_SHORT).show();
                        }
                    });
                } else {
                    Toast.makeText(LactationEditActivity.this, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }


    private void breastfeedingPickerDialog() {
        // Inflar el layout personalizado
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_number_picker, null);

        final NumberPicker numberPicker = dialogView.findViewById(R.id.dialog_number_picker);
        numberPicker.setMinValue(1);
        numberPicker.setMaxValue(2);

        // Descripciones para los valores
        final String[] descriptions = {"Seno Izquierdo", "Seno Derecho"};
        numberPicker.setDisplayedValues(descriptions);

        // Crear el diálogo
        int style = android.app.AlertDialog.THEME_HOLO_LIGHT;
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this, style);
        builder.setTitle("Seleccionar seno")
                .setView(dialogView)
                .setPositiveButton("Aceptar", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        int selectedValue = numberPicker.getValue();
                        // Guarda el valor numérico (1 o 2) como "tag" en el campo
                        etSeno.setTag(selectedValue);
                        // Muestra la descripción al usuario
                        etSeno.setText(descriptions[selectedValue - 1]);
                    }
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }


    private void initDatePicker() {
        DatePickerDialog.OnDateSetListener dateSetListener = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                month = month + 1; // Los meses en Calendar comienzan en 0
                Calendar selectedDate = Calendar.getInstance();
                selectedDate.set(year, month - 1, dayOfMonth);
                etFecha.setText(formatDate(selectedDate));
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


    private String formatDateToDisplay(String date) {
        try {
            SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            return outputFormat.format(inputFormat.parse(date));
        } catch (Exception e) {
            e.printStackTrace();
            return date; // Devuelve la fecha original si ocurre un error
        }
    }

    /**
     * Devuelve la descripción del seno basada en su valor numérico
     */
    private String getSenoDescription(int seno) {
        if (seno == 1) {
            return "Seno Izquierdo";
        } else if (seno == 2) {
            return "Seno Derecho";
        } else {
            return "Desconocido"; // Manejo de valores inesperados
        }
    }
}
