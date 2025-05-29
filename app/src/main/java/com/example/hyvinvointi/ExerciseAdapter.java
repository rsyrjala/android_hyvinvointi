package com.example.hyvinvointi;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ExerciseAdapter extends ListAdapter<ExerciseEntry, ExerciseAdapter.ExerciseViewHolder> {

    public ExerciseAdapter() {
        super(DIFF_CALLBACK);
    }

    private static final DiffUtil.ItemCallback<ExerciseEntry> DIFF_CALLBACK =
            new DiffUtil.ItemCallback<ExerciseEntry>() {
                @Override
                public boolean areItemsTheSame(@NonNull ExerciseEntry oldItem, @NonNull ExerciseEntry newItem) {
                    return oldItem.getId() == newItem.getId(); // ID:n perusteella
                }

                @Override
                public boolean areContentsTheSame(@NonNull ExerciseEntry oldItem, @NonNull ExerciseEntry newItem) {
                    return oldItem.getId() == newItem.getId() &&
                            oldItem.getType().equals(newItem.getType()) &&
                            oldItem.getDuration() == newItem.getDuration() &&
                            oldItem.getFeeling() == newItem.getFeeling() &&
                            oldItem.getDate() == newItem.getDate();
                }
            };

    @NonNull
    @Override
    public ExerciseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_exercise_entry, parent, false);
        return new ExerciseViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ExerciseViewHolder holder, int position) {
        ExerciseEntry entry = getItem(position);
        holder.tvDate.setText(formatDate(entry.getDate()));
        holder.tvType.setText("Laji: " + entry.getType());
        holder.tvDuration.setText("Kesto: " + entry.getDuration() + " h");
        holder.ratingBar.setRating(entry.getFeeling());
    }

    static class ExerciseViewHolder extends RecyclerView.ViewHolder {
        TextView tvDate, tvType, tvDuration;
        RatingBar ratingBar;

        public ExerciseViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDate = itemView.findViewById(R.id.textViewDate);
            tvType = itemView.findViewById(R.id.textViewType);
            tvDuration = itemView.findViewById(R.id.textViewDuration);
            ratingBar = itemView.findViewById(R.id.rbItemFeeling);
        }
    }
    private String formatDate(long timestamp) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault());
        return sdf.format(new Date(timestamp));
    }
}


