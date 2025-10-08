package com.example.babycare;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.babycare.Clases.LactationData;

public class BreastfeedingDetailActivity extends AppCompatActivity {

    private TextView dateTextView;
    private TextView startTimeTextView;
    private TextView endTimeTextView;
    private TextView breastTextView;
    private TextView notesTextView;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_breastfeeding_list);

        dateTextView = findViewById(R.id.dateTextView);
        startTimeTextView = findViewById(R.id.startTimeTextView);
        endTimeTextView = findViewById(R.id.endTimeTextView);
        breastTextView = findViewById(R.id.breastTextView);
        notesTextView = findViewById(R.id.notesTextView);

        // Obtener el registro de lactancia de la intención
        LactationData record = (LactationData) getIntent().getSerializableExtra("lactation_data");

        if (record != null) {
            dateTextView.setText(record.getFecha().split("T")[0]);
            startTimeTextView.setText(record.getHora_inicio());
            endTimeTextView.setText(record.getHora_fin());
            breastTextView.setText(record.getSeno() == 0 ? "Izquierdo" : "Derecho");
            notesTextView.setText(record.getNotas());
        }
    }
}
