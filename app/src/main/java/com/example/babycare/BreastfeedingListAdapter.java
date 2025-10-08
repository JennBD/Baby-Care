package com.example.babycare;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.example.babycare.Clases.LactationData;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class BreastfeedingListAdapter extends RecyclerView.Adapter<BreastfeedingListAdapter.BreastfeedingRecordViewHolder> {

    private List<LactationData> breastfeedingList;
    private Context context;

    public BreastfeedingListAdapter(List<LactationData> breastfeedingList, Context context) {
        this.breastfeedingList = breastfeedingList;
        this.context = context;
    }

    @NonNull
    @Override
    public BreastfeedingRecordViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_list_breastfeeding, parent, false);
        return new BreastfeedingRecordViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BreastfeedingRecordViewHolder holder, int position) {
        LactationData record = breastfeedingList.get(position);
        holder.dateTextView.setText(record.getFecha().split("T")[0]);
        holder.timeTextView.setText(record.getHora_inicio() + " - " + record.getHora_fin());
        holder.durationTextView.setText("Seno: " + (record.getSeno() == 0 ? "Izquierdo" : "Derecho"));
        holder.notesTextView.setText(record.getNotas());

        // Añadir un clic listener para abrir
        // Añadir un clic listener para abrir la actividad de detalles
        // En el adaptador de la lista
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(holder.itemView.getContext(), LactationDetailActivity.class);
            intent.putExtra("lactation_data", record);
            holder.itemView.getContext().startActivity(intent);
        });

    }

    @Override
    public int getItemCount() {
        return breastfeedingList.size();
    }

    @SuppressLint("NotifyDataSetChanged")
    public void updateData(List<LactationData> newData) {
        this.breastfeedingList = newData;
        notifyDataSetChanged();  // Notificar al adaptador que los datos han cambiado
    }

    static class BreastfeedingRecordViewHolder extends RecyclerView.ViewHolder {
        TextView dateTextView;
        TextView timeTextView;
        TextView durationTextView;
        TextView notesTextView;

        public BreastfeedingRecordViewHolder(@NonNull View itemView) {
            super(itemView);
            dateTextView = itemView.findViewById(R.id.dateTextView);
            timeTextView = itemView.findViewById(R.id.timeTextView);
            durationTextView = itemView.findViewById(R.id.durationTextView);
            notesTextView = itemView.findViewById(R.id.notesTextView);
        }
    }
}