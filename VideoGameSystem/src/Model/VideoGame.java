package Model;

import javafx.beans.property.StringProperty;

import java.util.Arrays;
import java.util.Objects;

public class VideoGame
{
  private String title;
  private Console console;
  private PlayTime playtime;
  private MyDate myDate;
  private Genre[] genres;
  private static final int MAX_NUMBER_OF_GENRES = 12;

  public VideoGame(String title, Console console, PlayTime playTime, Genre[] genres)
  {
    if(title == null || title.isBlank())
    {
      throw new IllegalArgumentException("Title cannot be null or blank");
    }
    if(console == null)
    {
      throw new IllegalArgumentException("Console cannot be null");
    }
    if(genres == null)
    {
      throw new IllegalArgumentException("Genres cannot be null");
    }
    this.title = title;
    this.console = console;
    setPlayTime(playTime.copy());
    this.myDate = myDate.copy();
    setGenres(genres);
  }
  public VideoGame(String title, Console console, Genre[] genres)
  {
    if(title == null || title.isBlank())
    {
      throw new IllegalArgumentException("Title cannot be null or blank");
    }
    if(console == null)
    {
      throw new IllegalArgumentException("Console cannot be null");
    }
    if(genres == null)
    {
      throw new IllegalArgumentException("Genres cannot be null");
    }
    this.title = title;
    this.console = console;
    this.playtime = new PlayTime(0,0);
    this.myDate = myDate.copy();
    setGenres(genres);
  }
  public String getTitle()
  {
    return title;
  }
  public Console getConsole()
  {
    return console;
  }
  public PlayTime getPlaytime()
  {
    return playtime.copy();
  }
  public MyDate getDateAdded()
  {
    return myDate.copy();
  }
  public Genre[] getGenres()
  {
   return genres.clone();
  }
  public void setPlayTime(PlayTime playTime)
  {
    if (playTime == null)
    {
      throw new IllegalArgumentException("Playtime cannot be null");
    }

    this.playtime = playTime.copy();
  }
  public void setGenres(Genre[] genres) {
    if (genres == null || genres.length < 1 || genres.length > MAX_NUMBER_OF_GENRES)
    {
      throw new IllegalArgumentException(
          "A game must have 1-" + MAX_NUMBER_OF_GENRES + " genres");
    }

    for (int i = 0; i < genres.length; i++) {
      if (genres[i] == null) {
        throw new IllegalArgumentException("Genre cannot be null");
      }
      for (int j = i + 1; j < genres.length; j++) {
        if (genres[i] == genres[j]) {
          throw new IllegalArgumentException("Duplicate genre: " + genres[i]);
        }
      }
    }

    this.genres = genres.clone();
  }
  @Override public boolean equals(Object obj)
  {
    if (obj == null || obj.getClass() != getClass())
    {
      return false;
    }
    VideoGame other = (VideoGame) obj;
    return title.equals(other.title) && Objects.equals(playtime, other.playtime)
        && console.equals(other.console) && myDate.equals(other.myDate) && Arrays.equals(genres, other.genres);
  }
  public String genretoString(Genre[] genres)
  {
    StringBuilder sb = new StringBuilder();
    for(int i = 0;i<genres.length;i++)
    {
      if(i>0)
      {
        sb.append(", ");
      }
      sb.append(genres[i]);
    }
    return sb.toString();
  }
  @Override public String toString()
  {
    return title + " (" + console + ", " + playtime + ", " + genretoString(genres) + ", " + myDate + ")";
  }
}
