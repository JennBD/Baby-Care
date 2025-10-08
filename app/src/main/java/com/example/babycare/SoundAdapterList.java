package com.example.babycare;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.babycare.Clases.SoundItem;

import java.util.List;

public class SoundAdapterList extends RecyclerView.Adapter<SoundAdapterList.SoundViewHolder> {

    private List<SoundItem> soundItemList;

    public static class SoundViewHolder extends RecyclerView.ViewHolder {
        public ImageView imageViewMini, imageView;
        public TextView textViewAdditional, textViewTitle, textViewDescription;

        public SoundViewHolder(View itemView) {
            super(itemView);
            imageViewMini = itemView.findViewById(R.id.imageViewMini);
            imageView = itemView.findViewById(R.id.imageView);
            textViewAdditional = itemView.findViewById(R.id.textViewAdditional);
            textViewTitle = itemView.findViewById(R.id.textViewTitle);
            textViewDescription = itemView.findViewById(R.id.textViewDescription);
        }
    }

    public SoundAdapterList(List<SoundItem> soundItemList, SoundListActivity soundListActivity) {
        this.soundItemList = soundItemList;
    }

    @NonNull
    @Override
    public SoundViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_sound_item, parent, false);
        return new SoundViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SoundViewHolder holder, int position) {
        SoundItem currentItem = soundItemList.get(position);

        holder.imageViewMini.setImageResource(R.drawable.soundalert);
        holder.imageView.setImageResource(R.drawable.soundalert);
        holder.textViewAdditional.setText(currentItem.getAdditionalText());
        holder.textViewTitle.setText(currentItem.getTitle());
        holder.textViewDescription.setText(currentItem.getDescription());
    }

    @Override
    public int getItemCount() {
        return soundItemList.size(); // Return the size of the list
    }
}

