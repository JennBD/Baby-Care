package com.example.babycare.Clases;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

public class SoundItem {
    private String _id;
    private List<Baby> baby;
    private String fecha;
    private int estado;
    private String userID;

    public String get_id() {
        return _id;
    }

    public List<Baby> getBaby() {
        return baby;
    }

    public String getFecha() {
        return fecha;
    }

    public int getEstado() {
        return estado;
    }

    public String getUserID() {
        return userID;
    }

    public String getAdditionalText() {
        String dateTimeString = getFecha();
        try {
            // Formato original del backend
            SimpleDateFormat originalFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
            originalFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            Date date = originalFormat.parse(dateTimeString);

            // Ajustar la fecha para la zona horaria deseada (-6 horas)
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.add(Calendar.HOUR_OF_DAY, -6);
            Date adjustedDate = calendar.getTime();

            // Formato deseado para la hora
            SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm");
            String formattedTime = timeFormat.format(adjustedDate);

            return formattedTime;
        } catch (Exception e) {
            e.printStackTrace();
            return dateTimeString; // En caso de error, retornar el string original
        }
    }

    public String getTitle() {
        String dateTimeString = getFecha();
        try {
            // Formato original del backend
            SimpleDateFormat originalFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
            Date date = originalFormat.parse(dateTimeString);

            // Formato deseado para la fecha
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
            String formattedDate = dateFormat.format(date);

            return formattedDate;
        } catch (Exception e) {
            e.printStackTrace();
            return dateTimeString; // En caso de error, retornar el string original
        }
    }

    public String getDescription() {
        if (estado == 1) {
            return "Se han detectado sonidos prolongados, supervisa al bebé.";
        } else if (estado == 2) {
            return "Apnea del sueño.";
        } else if (estado == 3) {
            return "Estado normal, bebé durmiendo.";
        }else {
            return "Estado desconocido.";
        }
    }

    public static class Baby {
        private String id_bebe;
        private String nombre;
        private String apellido;

        public String getId_bebe() {
            return id_bebe;
        }

        public String getNombre() {
            return nombre;
        }

        public String getApellido() {
            return apellido;
        }
    }
}
