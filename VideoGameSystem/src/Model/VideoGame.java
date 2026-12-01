package Model;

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
    this.playtime = playTime.copy();
    this.myDate = myDate.copy();
    updateGenres(genres);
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
    updateGenres(genres);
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
  public void setPlayTime(int minutes, int hours)
  {
    if (minutes >= 60 || minutes < 0 || hours < 0)
    {
      throw new IllegalArgumentException("Time incorrect" + hours + minutes);
    }
    if(playtime == null)
    {
      playtime = new PlayTime(minutes, hours);
    }
    else
    {
      playtime.setPlayTime(minutes, hours);
    }
  }
  public void updateGenres(Genre[] genres) {
    if (genres == null || genres.length < 1 || genres.length > MAX_NUMBER_OF_GENRES) {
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
}
