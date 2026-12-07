package View;

import Model.VideoGame;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class VideoGameViewModel
{
  private StringProperty titleProperty;
  private StringProperty consoleProperty;
  private StringProperty playTimeProperty;
  private StringProperty dateAddedProperty;
  private StringProperty genresProperty;
  private VideoGame videoGame;

  public VideoGameViewModel()
  {
    titleProperty = new SimpleStringProperty("");
    consoleProperty = new SimpleStringProperty("");
    playTimeProperty = new SimpleStringProperty("");
    dateAddedProperty = new SimpleStringProperty("");
    genresProperty = new SimpleStringProperty("");
  }
  public VideoGameViewModel(VideoGame videoGame)
  {
    if(videoGame == null)
    {
      throw new IllegalArgumentException("VideoGame cannot be null");
    }
    titleProperty = new SimpleStringProperty(videoGame.getTitle());
    consoleProperty = new SimpleStringProperty(videoGame.getConsole().toString());
    playTimeProperty = new SimpleStringProperty(videoGame.getPlaytime().toString());
    dateAddedProperty = new SimpleStringProperty(videoGame.getDateAdded().toString());
    genresProperty = new SimpleStringProperty(videoGame.genretoString(videoGame.getGenres()));
    this.videoGame = videoGame;
  }
  public StringProperty getTitleProperty()
  {
    return titleProperty;
  }
  public StringProperty getConsoleProperty()
  {
    return consoleProperty;
  }
  public StringProperty getPlayTimeProperty()
  {
    return playTimeProperty;
  }
  public StringProperty getDateAddedProperty()
  {
    return dateAddedProperty;
  }
  public StringProperty getGenresProperty()
  {
    return genresProperty;
  }
  public VideoGame getVideoGame()
  {
    return videoGame;
  }
}
