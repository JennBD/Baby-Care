package com.example.babycare;

import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.DatePicker;
import android.widget.Button;
import android.widget.EditText;
import android.widget.NumberPicker;

import com.example.babycare.Clases.ApiUser;
import com.example.babycare.Clases.User;
import com.google.android.material.textfield.TextInputEditText;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

import android.util.Log;
import android.widget.Toast;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RegisterActivity extends AppCompatActivity {

    private DatePickerDialog datePickerDialog;
    private ApiUser apiUser;
    private Button dateButton;
    private TextInputEditText editTextRegisterTipoUsuario, editTextRegisterNombre, editTextRegisterApellido, editTextRegisterNumeroTelefono, editTextRegisterContrasena, editTextRegisterCorreoElectronico;

    private EditText editTextRegisterFechaNacimiento;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        initDatePicker();



        // Inicializar vistas
        editTextRegisterTipoUsuario = findViewById(R.id.register_tipo_usuario);
        editTextRegisterNombre = findViewById(R.id.register_nombre);
        editTextRegisterApellido = findViewById(R.id.register_apellido);

        editTextRegisterFechaNacimiento = findViewById(R.id.register_fecha_nacimiento);
        editTextRegisterNumeroTelefono = findViewById(R.id.register_numero_telefono);
        editTextRegisterCorreoElectronico = findViewById(R.id.register_correo_electronico);
        editTextRegisterContrasena = findViewById(R.id.register_contrasena);

        // Configurar click listener para mostrar el NumberPicker
        editTextRegisterTipoUsuario.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showNumberPickerDialog();
            }
        });

        // Configurar click listener para mostrar el DatePicker


        Button registerButton = findViewById(R.id.register_btn);
        registerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String tipoUsuarioStr = editTextRegisterTipoUsuario.getText().toString().trim();
                if (tipoUsuarioStr.isEmpty()) {
                    Toast.makeText(RegisterActivity.this, "Selecciona un rol", Toast.LENGTH_SHORT).show();
                    return;
                }
                int tipo_usuario = Integer.parseInt(tipoUsuarioStr);

                String nombre = editTextRegisterNombre.getText().toString().trim();
                String apellido = editTextRegisterApellido.getText().toString().trim();
                String fecha_nacimiento = editTextRegisterFechaNacimiento.getText().toString().trim();
                String numero_telefono = editTextRegisterNumeroTelefono.getText().toString().trim();
                String correo_electronico = editTextRegisterCorreoElectronico.getText().toString().trim();
                String contrasena = editTextRegisterContrasena.getText().toString().trim();

                if (nombre.isEmpty() || apellido.isEmpty() || fecha_nacimiento.isEmpty() || numero_telefono.isEmpty() ||
                        correo_electronico.isEmpty() || contrasena.isEmpty()) {
                    // Mostrar mensaje de error si falta algún dato
                    Log.e("Registro", "Error: Todos los campos son obligatorios");
                    Toast.makeText(RegisterActivity.this, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show();
                    return;
                }

                String passwordError = getPasswordError(contrasena);
                if (passwordError != null) {
                    // Mostrar mensaje de error específico
                    Toast.makeText(RegisterActivity.this, passwordError, Toast.LENGTH_SHORT).show();
                    return;
                }


                // Validar la dirección de correo electrónico
                if (!isValidEmail(correo_electronico)) {
                    Toast.makeText(RegisterActivity.this, "Correo electrónico no válido", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Configurar el interceptor de logging para Retrofit
                HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
                logging.setLevel(HttpLoggingInterceptor.Level.BODY);

                // Crear un cliente OkHttpClient con el interceptor de logging
                OkHttpClient.Builder httpClient = new OkHttpClient.Builder();
                httpClient.addInterceptor(logging);

                // Inicializar Retrofit
                Retrofit retrofit = new Retrofit.Builder()
                        .baseUrl("https://4363s7ige1.execute-api.us-east-1.amazonaws.com/")
                        .addConverterFactory(GsonConverterFactory.create())
                        .client(httpClient.build())
                        .build();

                ApiUser apiUser = retrofit.create(ApiUser.class);

                Log.d("Registro", "Tipo de usuario: " + tipo_usuario);
                Log.d("Registro", "Nombre: " + nombre);
                Log.d("Registro", "Apellido: " + apellido);
                Log.d("Registro", "Fecha de nacimiento: " + fecha_nacimiento);
                Log.d("Registro", "Número de teléfono: " + numero_telefono);
                Log.d("Registro", "Correo electrónico: " + correo_electronico);
                Log.d("Registro", "Contraseña: " + contrasena);

                // Llamada a la API para registrar al usuario
                User user = new User(nombre, apellido, fecha_nacimiento, numero_telefono, correo_electronico, contrasena, tipo_usuario);

                Call<User> call = apiUser.REGISTER_CALL(user);
                call.enqueue(new Callback<User>() {
                    @Override
                    public void onResponse(Call<User> call, Response<User> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            Toast.makeText(RegisterActivity.this, "¡Registro exitoso!", Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
                            startActivity(intent);
                            finish();
                        } else {
                            String errorMessage = "Error desconocido";
                            if (response.errorBody() != null) {
                                try {
                                    errorMessage = response.errorBody().string();
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                            }
                            if (errorMessage != null) {
                                if (errorMessage.contains("correo electrónico")) {
                                    Toast.makeText(RegisterActivity.this, "Error en el correo electrónico", Toast.LENGTH_SHORT).show();
                                } else if (errorMessage.contains("contraseña")) {
                                    Toast.makeText(RegisterActivity.this, "Error en la contraseña", Toast.LENGTH_SHORT).show();
                                } else if (errorMessage.contains("tipo_usuario")) {
                                    Toast.makeText(RegisterActivity.this, "Error en el tipo de usuario", Toast.LENGTH_SHORT).show();
                                } else if (errorMessage.contains("fecha_nacimiento")) {
                                    Toast.makeText(RegisterActivity.this, "Error en la fecha de nacimiento", Toast.LENGTH_SHORT).show();
                                } else {
                                    Toast.makeText(RegisterActivity.this, "Error en el registro: " + errorMessage, Toast.LENGTH_SHORT).show();
                                }
                            } else {
                                Toast.makeText(RegisterActivity.this, "Error en el registro", Toast.LENGTH_SHORT).show();
                            }
                        }
                    }

                    @Override
                    public void onFailure(Call<User> call, Throwable t) {
                        Log.e("Registro", "Error al realizar la llamada a la API: " + t.getMessage());
                        Toast.makeText(RegisterActivity.this, "Error al conectar con el servidor", Toast.LENGTH_SHORT).show();
                    }
                });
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
        final String[] descriptions = {"Padre", "Cuidador"};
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
                        editTextRegisterTipoUsuario.setText(String.valueOf(selectedValue));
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
                editTextRegisterFechaNacimiento.setText(formatDate(selectedDate));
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

    public void openDatePicker(View view) {
        datePickerDialog.show();
    }


    private String getPasswordError(String password) {
        if (password.length() < 8) {
            return "La contraseña debe tener al menos 8 caracteres";
        }
        if (!password.matches(".*[A-Z].*")) {
            return "La contraseña debe tener al menos una letra mayúscula";
        }
        if (!password.matches(".*[a-z].*")) {
            return "La contraseña debe tener al menos una letra minúscula";
        }
        if (!password.matches(".*\\d.*")) {
            return "La contraseña debe tener al menos un número";
        }
        if (!password.matches(".*[@$!%*?&].*")) {
            return "La contraseña debe tener al menos un símbolo especial (@$!%*?&)";
        }
        return null;
    }


    private boolean isValidEmail(String email) {
        String emailPattern = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+";
        return email.matches(emailPattern);
    }



}