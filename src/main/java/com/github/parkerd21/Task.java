
package com.github.parkerd21;

import java.time.LocalDateTime;
import java.util.UUID;

public class Task 
{
  public enum Status 
  {
    NOT_DONE,
    IN_PROGRESS,
    DONE
  }

  private String id;
  private String description;
  private Status status;
  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;

  public Task(String description)
  {
    this.id = UUID.randomUUID().toString().substring(0, 8);
    this.description = description;
    createdAt = LocalDateTime.now();
    updatedAt = LocalDateTime.from(createdAt);
    status = Status.NOT_DONE;
  }

  public String getId()
  {
    return id;
  }

  public Status getStatus()
  {
    return status;
  }

  public void setDescription(String description)
  {
    if (this.description.equals(description))
      return;
    this.description = description;
    updatedAt = LocalDateTime.now();
  }

  public String getDescription()
  {
    return description;
  }

  public LocalDateTime getCreatedAt()
  {
    return createdAt;
  }

  public LocalDateTime getUpdatedAt()
  {
    return updatedAt;
  }

  public void markDone()
  {
    if (status.equals(Status.DONE))
      return;
    status = Status.DONE;
    updatedAt = LocalDateTime.now();
  }

  public void markInProgress()
  {
    if (status.equals(Status.IN_PROGRESS))
      return;
    status = Status.IN_PROGRESS;
    updatedAt = LocalDateTime.now();
  }
}
