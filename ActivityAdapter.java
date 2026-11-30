package com.example.configapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

//Bridges UI and data
public class ActivityAdapter extends RecyclerView.Adapter<ActivityAdapter.ViewHolder> {

    //Defines a callback method that is activated when a button is clicked by the user
    public interface OnItemClickListener {
        void onItemClick(String item);
    }

    private final List<String> items;
    private final OnItemClickListener listener;

    //A constructor uses items list and the callback (listener) from the activity where the
    //adapter is created
    //e.g. tasks activity will use tasks list
    public ActivityAdapter(List<String> items, OnItemClickListener listener) {
        this.items = items;
        this.listener = listener;
    }

    //Creates and initializes the ViewHolder and the View it is linked to, but it is not given the
    //data yet, cannot be null
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_activity, parent, false);
        return new ViewHolder(view);
    }

    //Associates the ViewHolder with our data the RecyclerView will display, this is used
    //across the app
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String item = items.get(position);
        holder.tvName.setText(item);
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(item);
            }
        });
    }

    //Tells the RecyclerView how many items (tasks) it needs to put on the screen
    @Override
    public int getItemCount() {
        return items.size();
    }

    //The ViewHolder tells us about each item in the RecyclerView and stores item references
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
        }
    }
}
