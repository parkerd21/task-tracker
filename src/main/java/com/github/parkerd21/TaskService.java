package com.github.parkerd21;
import java.util.List;
import java.util.ArrayList;

public class TaskService 
{
  private List<Task> tasks;
  private TaskRepository taskRepository;

  public TaskService(TaskRepository taskRepository)
  {
    this.taskRepository = taskRepository;
  }

  public void addTask(String description)
  {
    Task task = new Task(description);
    taskRepository.addTask(task);
  }

}
