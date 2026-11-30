package com.example.configapp;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class TaskActivity extends AppCompatActivity {

    private ActivityAdapter adapter;
    private TextView tvEmpty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tasks);

        tvEmpty = findViewById(R.id.tvEmpty);
        RecyclerView rv = findViewById(R.id.rvTasks);
        rv.setLayoutManager(new LinearLayoutManager(this));

        adapter = new ActivityAdapter(TaskStore.tasks, name -> {
            int index = TaskStore.tasks.indexOf(name);
            if (index != -1) {
                TaskStore.tasks.remove(index);
                adapter.notifyItemRemoved(index);
                updateEmpty();
            }
        });
        rv.setAdapter(adapter);
        updateEmpty();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        updateEmpty();
    }

    private void updateEmpty() {
        if (tvEmpty != null) {
            tvEmpty.setVisibility(TaskStore.tasks.isEmpty() ? View.VISIBLE : View.GONE);
        }
    }
}
