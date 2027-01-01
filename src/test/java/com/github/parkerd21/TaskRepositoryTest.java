package com.github.parkerd21;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class TaskRepositoryTest 
{
  @InjectMocks
  TaskRepository taskRepository;

  @Test
  public void addTask()
  {
    Task task = new Task("My test");
    taskRepository.addTask(task);
  }
  
}
