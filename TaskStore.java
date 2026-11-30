package com.example.configapp;

import java.util.ArrayList;
import java.util.List;

//Incomplete
public class TaskStore {
    private static final List<String> tasks = new ArrayList<>();

    //Adds a new task, checks for duplicates in the tasks list
    public static boolean newTask(String task) {
        if (tasks.contains(task)) {
            return false;
        }
        tasks.add(task);
        return true;
    }

    //Removes the selected task from the tasks list, returns the new list without the task
    public static boolean removeTask(String task) {
        return tasks.remove(task);
    }

    //Returns a copy of the list to the activity
    public static List<String> getTasks() {
        return new ArrayList<>(tasks);
    }
}
