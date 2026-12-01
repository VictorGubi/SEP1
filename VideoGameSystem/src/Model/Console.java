package Model;

import java.util.Objects;

public class Console
{
  private String consoleName;
  private String model;

  public Console(String consoleName, String model)
  {
    if (consoleName == null || consoleName.isBlank())
    {
      throw new IllegalArgumentException("ConsoleName cannot be null or blank");
    }
    this.consoleName = consoleName;
    this.model = model;
  }

  public String getConsoleName()
  {
    return consoleName;
  }

  public String getModel()
  {
    return model;
  }

  @Override public boolean equals(Object obj)
  {
    if (obj == null || obj.getClass() != getClass())
    {
      return false;
    }
    Console other = (Console) obj;
    return consoleName.equals(other.consoleName) && Objects.equals(model, other.model);
  }
  @Override public String toString()
  {
    if(model == null || model.isBlank())
    {
      model = "";
    }
    return consoleName + " " + model;
  }
}
