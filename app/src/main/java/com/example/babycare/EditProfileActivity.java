package com.example.babycare;

import android.app.AlertDialog;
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

import androidx.appcompat.app.AppCompatActivity;

import com.example.babycare.Clases.ApiUser;
import com.example.babycare.Clases.User;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class EditProfileActivity extends AppCompatActivity {

    private DatePickerDialog datePickerDialog;
    private EditText editProfileNombre, editProfileTipoUsuario, editProfileApellido,
            editProfileNumeroTelefono, editProfileCorreoElectronico, editProfileContrasena, editProfileFechaNacimiento;
    private Button editProfileButtonModificarInformacion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        initDatePicker();

        // Inicializar vistas
        editProfileTipoUsuario = findViewById(R.id.edit_profile_tipo_usuario);
        editProfileNombre = findViewById(R.id.edit_profile_nombre);
        editProfileApellido = findViewById(R.id.edit_profile_apellido);
        editProfileFechaNacimiento = findViewById(R.id.edit_profile_fecha_nacimiento);
        editProfileNumeroTelefono = findViewById(R.id.edit_profile_numero_telefono);
        editProfileCorreoElectronico = findViewById(R.id.edit_profile_correo_electronico);
        editProfileContrasena = findViewById(R.id.edit_profile_contrasena);
        editProfileButtonModificarInformacion = findViewById(R.id.edit_profile_modificar_informacion);



        editProfileFechaNacimiento.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                datePickerDialog.show();
            }
        });

        // Llenar campos
        populateFields();

        editProfileButtonModificarInformacion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                modificarInformacionUsuario();
            }
        });
    }

    private void populateFields() {
        Intent intent = getIntent();
        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE);

        // Obtener datos de Intent o SharedPreferences
        String nombre = intent.getStringExtra("nombre");
        if (nombre == null || nombre.isEmpty()) {
            nombre = sharedPreferences.getString("nombre", "");
        }

        String apellido = intent.getStringExtra("apellido");
        if (apellido == null || apellido.isEmpty()) {
            apellido = sharedPreferences.getString("apellido", "");
        }

        String fechaNacimiento = intent.getStringExtra("fecha_nacimiento");
        if (fechaNacimiento == null || fechaNacimiento.isEmpty()) {
            fechaNacimiento = sharedPreferences.getString("fecha_nacimiento", "");
        }

        String numeroTelefono = intent.getStringExtra("numero_telefono");
        if (numeroTelefono == null || numeroTelefono.isEmpty()) {
            numeroTelefono = sharedPreferences.getString("numero_telefono", "");
        }

        String correoElectronico = intent.getStringExtra("correo_electronico");
        if (correoElectronico == null || correoElectronico.isEmpty()) {
            correoElectronico = sharedPreferences.getString("correo_electronico", "");
        }


        int tipoUsuario = sharedPreferences.getInt("tipo_usuario", -1);

        String tipoUsuarioTexto;
        switch (tipoUsuario) {
            case 1:
                tipoUsuarioTexto = "Padre";
                break;
            case 2:
                tipoUsuarioTexto = "Cuidador";
                break;
            default:
                tipoUsuarioTexto = "Desconocido"; // Manejo de caso por defecto
                break;
        }

        // Rellenar campos
        editProfileNombre.setText(nombre);
        editProfileApellido.setText(apellido);
        editProfileFechaNacimiento.setText(formatFecha(fechaNacimiento));
        editProfileNumeroTelefono.setText(numeroTelefono);
        editProfileCorreoElectronico.setText(correoElectronico);
        //editProfileTipoUsuario.setText(String.valueOf(tipoUsuario));
        editProfileTipoUsuario.setText(tipoUsuarioTexto); // Mostrar texto en la interfaz
        editProfileTipoUsuario.setTag(tipoUsuario);
    }

    private void modificarInformacionUsuario() {
        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE);
        String token = sharedPreferences.getString("token", null);
        String userId = sharedPreferences.getString("userId", null);


        String nombre = editProfileNombre.getText().toString();
        String apellido = editProfileApellido.getText().toString();
        String fechaNacimiento = editProfileFechaNacimiento.getText().toString();
        String numeroTelefono = editProfileNumeroTelefono.getText().toString();
        String correoElectronico = editProfileCorreoElectronico.getText().toString();
        String contrasena = editProfileContrasena.getText().toString();
        //int tipoUsuario = Integer.parseInt(editProfileTipoUsuario.getText().toString());
        int tipoUsuario = (int) editProfileTipoUsuario.getTag();

        if (nombre.isEmpty() || apellido.isEmpty() || fechaNacimiento.isEmpty() ||
                numeroTelefono.isEmpty() || correoElectronico.isEmpty() || contrasena.isEmpty()) {
            Toast.makeText(EditProfileActivity.this, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        // Validar correo electrónico
        if (!isValidEmail(correoElectronico)) {
            Toast.makeText(EditProfileActivity.this, "Correo electrónico no válido", Toast.LENGTH_SHORT).show();
            return;
        }



        // Validar contraseña
        String passwordError = getPasswordError(contrasena);
        if (passwordError != null) {
            Toast.makeText(EditProfileActivity.this, passwordError, Toast.LENGTH_SHORT).show();
            return;
        }

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://4363s7ige1.execute-api.us-east-1.amazonaws.com")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiUser apiUser = retrofit.create(ApiUser.class);
        User user = new User(nombre, apellido, fechaNacimiento, numeroTelefono, correoElectronico, contrasena, tipoUsuario);

        Call<User> call = apiUser.updateUser("Bearer " + token, userId, user);
        call.enqueue(new Callback<User>() {
            @Override
            public void onResponse(Call<User> call, Response<User> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(EditProfileActivity.this, "Datos actualizados correctamente", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(EditProfileActivity.this, "Error al actualizar los datos del usuario", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<User> call, Throwable t) {
                Toast.makeText(EditProfileActivity.this, "Error de conexión: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private String formatFecha(String fecha) {
        if (fecha == null || fecha.isEmpty()) {
            return "";
        }
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            Date date = sdf.parse(fecha);
            sdf.applyPattern("dd-MM-yyyy");
            return sdf.format(date);
        } catch (ParseException e) {
            e.printStackTrace();
            return fecha;
        }
    }

    private void initDatePicker() {
        DatePickerDialog.OnDateSetListener dateSetListener = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker datePicker, int year, int month, int day) {
                month = month + 1;
                Calendar selectedDate = Calendar.getInstance();
                selectedDate.set(year, month - 1, day);
                editProfileFechaNacimiento.setText(formatDate(selectedDate));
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