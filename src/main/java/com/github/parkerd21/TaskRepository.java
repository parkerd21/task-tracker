package com.github.parkerd21;

public class TaskRepository 
{
  public void addTask(Task task)
  {
    String jsonTask = toJsonString(task);
  }

  private String toJsonString(Task task)
  {
    StringBuilder json = new StringBuilder().append("{\n");
    buildJsonStringRow(json, "id", task.getId());
    buildJsonStringRow(json, "description", task.getDescription());
    buildJsonStringRow(json, "status", task.getStatus().toString());

    String result = json.toString();
    return result;
  }

  private StringBuilder buildJsonStringRow(StringBuilder sb, String key, String value)
  {
    return sb.append("\t\"" + key + "\": \"").append(value).append("\",\n");
  }

  private int insertJsonTask(String jsonTask)
  {
    return 0;
  }
}
