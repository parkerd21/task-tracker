package com.github.parkerd21;

public class CommandParser 
{
  private final TaskService taskService;

  public CommandParser(TaskService taskService)
  {
    this.taskService = taskService;
  }

  public int execute(String[] args)
  {
    if (args.length == 0)
    {
      System.err.println("Error: No task provided");
    }
    
    String action = args[0].toLowerCase();

    switch(action)
    {
      case "add" -> 
      {
        taskService.addTask(args[1]); 
        return 0;
      }

      default ->
      {
        System.out.println("Action not recognized. Please try again");
        return 1;
      }
    }
  }
  
}
