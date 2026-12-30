package com.github.parkerd21;

public class Main 
{
  public static void main(String[] args) 
  {
    TaskRepository taskRepository = new TaskRepository();
    TaskService taskService = new TaskService(taskRepository);
    CommandParser commandParser = new CommandParser(taskService);
    
    try
    {
      commandParser.execute(args);
    }
    catch (IllegalArgumentException e)
    {
      System.err.println("Invalid error: " + e.getMessage());
      System.exit(2);
    }
    catch (Exception e)
    {
      System.err.println("Unexpected error: " + e.getMessage());
      System.exit(1);
    }
  }
}