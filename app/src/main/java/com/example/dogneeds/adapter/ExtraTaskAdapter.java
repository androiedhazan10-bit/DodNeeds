package com.example.dogneeds.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.dogneeds.R;
import com.example.dogneeds.model.routine.ExtraTask;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * RecyclerView Adapter displaying dynamic {@link ExtraTask} items inside the BottomSheet To-Do list.
 */
public class ExtraTaskAdapter extends RecyclerView.Adapter<ExtraTaskAdapter.ExtraTaskViewHolder> {

    public interface OnTaskCheckedChangeListener {
        void onTaskCheckedChanged(ExtraTask task, boolean isChecked);
    }

    private List<ExtraTask> tasks;
    private final OnTaskCheckedChangeListener listener;
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("MMM dd", Locale.US);

    public ExtraTaskAdapter(List<ExtraTask> tasks, OnTaskCheckedChangeListener listener) {
        this.tasks = tasks != null ? tasks : new ArrayList<>();
        this.listener = listener;
    }

    public void setTasks(List<ExtraTask> newTasks) {
        this.tasks = newTasks != null ? newTasks : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ExtraTaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_extra_task, parent, false);
        return new ExtraTaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ExtraTaskViewHolder holder, int position) {
        ExtraTask task = tasks.get(position);
        holder.tvTitle.setText(task.getTitle());

        String dateStr = task.getDueDate() > 0 ? dateFormat.format(new Date(task.getDueDate())) : "No due date";
        holder.tvSub.setText(String.format("%s • %s", dateStr, task.getType().name()));
        holder.tvTypeTag.setText(task.getType().name());

        // Remove listener while setting checked state to avoid triggering callback during scroll
        holder.cbTask.setOnCheckedChangeListener(null);
        holder.cbTask.setChecked(task.isCompleted());

        holder.cbTask.setOnCheckedChangeListener((buttonView, isChecked) -> {
            task.setCompleted(isChecked);
            if (listener != null) {
                listener.onTaskCheckedChanged(task, isChecked);
            }
        });
    }

    @Override
    public int getItemCount() {
        return tasks.size();
    }

    static class ExtraTaskViewHolder extends RecyclerView.ViewHolder {
        CheckBox cbTask;
        TextView tvTitle;
        TextView tvSub;
        TextView tvTypeTag;

        public ExtraTaskViewHolder(@NonNull View itemView) {
            super(itemView);
            cbTask = itemView.findViewById(R.id.cbExtraTask);
            tvTitle = itemView.findViewById(R.id.tvExtraTaskTitle);
            tvSub = itemView.findViewById(R.id.tvExtraTaskSub);
            tvTypeTag = itemView.findViewById(R.id.tvExtraTaskTypeTag);
        }
    }
}
