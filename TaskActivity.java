package com.example.configapp;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class TaskActivity extends AppCompatActivity {

    private ActivityAdapter adapter;
    private TextView tvEmpty;
    private final List<String> allTasks = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tasks);

        //Recycler view allows for scrolling because there may be many tasks to display
        tvEmpty = findViewById(R.id.tvEmpty);
        RecyclerView rv = findViewById(R.id.rvTasks);
        rv.setLayoutManager(new LinearLayoutManager(this));

        adapter = new ActivityAdapter(allTasks, name -> {
            //Uses the removeTask method from TaskStore
            if (TaskStore.removeTask(name)){
                refreshTasks();
            }
        });
        rv.setAdapter(adapter);
        updateEmpty();
    }

    private void refreshTasks(){
        //Clear method removes tasks from the allTasks list
        allTasks.clear();
        //Adds the updated tasks from the tasks list to the allTasks list
        allTasks.addAll(TaskStore.getTasks());
        //Moved from onResume to this method
        //Tells the program when changes to the data (tasks)
        adapter.notifyDataSetChanged();
        updateEmpty();
    }

    //Used when navigating back to the activity from another screen
    @Override
    protected void onResume() {
        super.onResume();
        refreshTasks();
    }

    private void updateEmpty() {
        if (tvEmpty != null) {
            tvEmpty.setVisibility(allTasks.isEmpty() ? View.VISIBLE : View.GONE);
        }
    }
}
