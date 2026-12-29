package com.github.parkerd21;

public class Main 
{
  public static void main(String[] args) 
  {
    TaskRepository taskRepository = new TaskRepository();
    TaskService taskService = new TaskService(taskRepository);
    CommandParser commandParser = new CommandParser(taskService);
    
    int exitCode = commandParser.execute(args);
    System.exit(exitCode);
  }
}