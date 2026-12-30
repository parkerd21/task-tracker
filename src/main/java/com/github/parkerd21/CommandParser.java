package com.github.parkerd21;

public class CommandParser 
{
  private final TaskService taskService;

  public CommandParser(TaskService taskService)
  {
    this.taskService = taskService;
  }

  public void execute(String[] args)
  {
    if (args == null || args.length == 0)
    {
      throw new IllegalArgumentException("No arguments provided");
    }
    
    String action = args[0].toLowerCase();

    switch(action)
    {
      case "add" -> handleAdd(args);
      default ->
      {
        throw new IllegalArgumentException("Action not recognized. Please try again");
      }
    }
  }

  private void handleAdd(String[] args)
  {
    if (args.length < 2)
      throw new IllegalArgumentException("Missing argument. Usage: add <description>");
  }
}
