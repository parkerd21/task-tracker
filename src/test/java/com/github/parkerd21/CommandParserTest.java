package com.github.parkerd21;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class CommandParserTest {
  @Mock 
  TaskService taskService;

  @InjectMocks
  CommandParser commandParser;
  
  @Test
  public void testExecute_add_nullArgs_throwsException()
  {
    IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> commandParser.execute(null));
    
    assertEquals("No arguments provided", ex.getMessage());
  }

  @Test
  public void testExecute_add_emptyArgs_throwsException()
  {
    IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> commandParser.execute(new String[]{}));
    
    assertEquals("No arguments provided", ex.getMessage());
  }

  @Test
  public void testExecute_add_missingArgument()
  {
    IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> commandParser.execute(new String[]{"add"}));
    
    assertEquals("Missing argument. Usage: add <description>", ex.getMessage());
  }

  @Test
  public void testExecute_add_uppercase()
  {
    assertDoesNotThrow(() -> commandParser.execute(new String[]{"ADD", "The description of the task"}));
  }

  @Test
  public void testExecute_add_mixedCasing()
  {
    assertDoesNotThrow(() -> commandParser.execute(new String[]{"aDd", "The description of the task"}));
  }

  @Test
  public void testExecute_add_happyPath()
  {
    assertDoesNotThrow(() -> commandParser.execute(new String[]{"add", "The description of the task"}));
  }
}
