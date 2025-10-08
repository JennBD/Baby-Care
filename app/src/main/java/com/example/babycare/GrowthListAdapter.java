package com.example.babycare;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.babycare.Clases.Growth;

import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class GrowthListAdapter extends RecyclerView.Adapter<GrowthListAdapter.GrowthRecordViewHolder> {

    private List<Growth> growthList;
    private Context context;

    public GrowthListAdapter(List<Growth> growthList, Context context) {
        this.growthList = growthList;
        this.context = context;
    }

    @NonNull
    @Override
    public GrowthRecordViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_growth_list_item, parent, false);
        return new GrowthRecordViewHolder(view);
    }


    @Override
    public void onBindViewHolder(@NonNull GrowthRecordViewHolder holder, int position) {
        Growth record = growthList.get(position);

        String formattedDate;
        try {
            // Convertir la fecha desde ISO 8601
            Instant instant = Instant.parse(record.getFecha());
            Date date = Date.from(instant);

            // Sumar un día
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.add(Calendar.DAY_OF_MONTH, 1); // Agrega un día a la fecha

            // Formatear la fecha para mostrarla
            SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd");
            formattedDate = outputFormat.format(calendar.getTime());
        } catch (Exception e) {
            e.printStackTrace();
            formattedDate = record.getFecha(); // Mostrar la fecha original si ocurre un error
        }

        holder.textViewTitle.setText(formattedDate); // Mostrar la fecha con el ajuste
        holder.textViewDescription.setText(record.getNotas());
        holder.imageView.setImageResource(R.drawable.pencil);

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(holder.itemView.getContext(), GrowthActivity.class);
            intent.putExtra("growth_record", record);
            holder.itemView.getContext().startActivity(intent);
        });
    }


    @Override
    public int getItemCount() {
        return growthList.size();
    }

    public static class GrowthRecordViewHolder extends RecyclerView.ViewHolder {
        TextView textViewTitle;
        TextView textViewDescription;
        ImageView imageView;

        public GrowthRecordViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewTitle = itemView.findViewById(R.id.textViewTitle);
            textViewDescription = itemView.findViewById(R.id.textViewDescription);
            imageView = itemView.findViewById(R.id.imageView);
        }
    }
}
