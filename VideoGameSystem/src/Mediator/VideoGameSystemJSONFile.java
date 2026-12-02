package Mediator;

import Model.VideoGameList;
import com.google.gson.Gson;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class VideoGameSystemJSONFile
    implements VideoGameSystemPersistence
{
  private Gson gson;

  public VideoGameSystemJSONFile()
  {
    this.gson = new Gson();
  }

  @Override
  public void save(VideoGameList videoGameList)
  {
    try
    {
      FileWriter writer = new FileWriter("VideoGame.JSON");
      gson.toJson(videoGameList, writer);
      writer.close();
    }
    catch(IOException e)
    {
      throw new PersistenceException(
          "Could not save file.", e);
    }
  }

  @Override
  public VideoGameList load()
  {
    try
    {
      FileReader reader = new FileReader("VideoGame.JSON");
      VideoGameList list =
          gson.fromJson(reader, VideoGameList.class);
      reader.close();
      return list;
    }
    catch(IOException e)
    {
      throw new PersistenceException(
          "Could not load file.", e);
    }
  }
}
