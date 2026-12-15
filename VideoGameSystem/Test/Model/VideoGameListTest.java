package Model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

class VideoGameTest
{
  @Test
  public void VideoGameToStringTest()
  {
    String title = "Fortnite";
    Console console = new Console("PlayStation", "4");
    PlayTime playTime = new PlayTime(0, 2);
    Genre[] genres = {Genre.ADVENTURE, Genre.ACTION};

    assertEquals("Fortnite (PlayStation 4, 2,00 timer, ADVENTURE, ACTION, 15-12-2026)",
        new VideoGame(title, console, playTime, genres).toString());
  }

  @Test
  public void VideoGameNullTest()
  {
    assertThrows(IllegalArgumentException.class, () -> {
      new VideoGame(
          null,
          null,
          null,
          null
      );
    });
  }

  @Test
  public void getMethodsTest()
  {
    String title = "Fortnite";
    Console console = new Console("PlayStation", "4");
    PlayTime playTime = new PlayTime(0, 2);
    Genre[] genres = {Genre.ADVENTURE, Genre.ACTION};
    VideoGame videoGame = new VideoGame(title, console, playTime, genres);

    assertEquals("Fortnite", videoGame.getTitle());
    assertEquals("PlayStation 4", videoGame.getConsole().toString());
    assertEquals("2,00 timer", videoGame.getPlaytime().toString());
    assertEquals("ADVENTURE, ACTION", videoGame.genretoString(genres));
  }

  @Test
  public void setTitleTest()
  {
    String title = "Fortnite";
    Console console = new Console("PlayStation", "4");
    PlayTime playTime = new PlayTime(0, 2);
    Genre[] genres = {Genre.ADVENTURE, Genre.ACTION};
    VideoGame videoGame = new VideoGame(title, console, playTime, genres);
    assertEquals("Fortnite (PlayStation 4, 2,00 timer, ADVENTURE, ACTION, 15-12-2026)",
        videoGame.toString());

    videoGame.setTitle("Overwatch");
    assertEquals( "Overwatch", videoGame.getTitle());
  }

  @Test
  public void setTitleToNullTest()
  {
    String title = "Fortnite";
    Console console = new Console("PlayStation", "4");
    PlayTime playTime = new PlayTime(0, 2);
    Genre[] genres = {Genre.ADVENTURE, Genre.ACTION};
    VideoGame videoGame = new VideoGame(title, console, playTime, genres);
    assertEquals("Fortnite (PlayStation 4, 2,00 timer, ADVENTURE, ACTION, 15-12-2026)",
        videoGame.toString());

    assertThrows(IllegalArgumentException.class, () -> {
      videoGame.setTitle(null);
    });

    assertThrows(IllegalArgumentException.class, () -> {
      videoGame.setTitle("");
    });
  }

  @Test
  public void setConsoleTest()
  {
    String title = "Fortnite";
    Console console = new Console("PlayStation", "4");
    PlayTime playTime = new PlayTime(0, 2);
    Genre[] genres = {Genre.ADVENTURE, Genre.ACTION};
    VideoGame videoGame = new VideoGame(title, console, playTime, genres);
    assertEquals("Fortnite (PlayStation 4, 2,00 timer, ADVENTURE, ACTION, 15-12-2026)",
        videoGame.toString());

    videoGame.setConsole(new Console("Xbox", "One"));
    assertEquals("Xbox One", videoGame.getConsole().toString());
  }

  @Test
  public void setConsoleToNullTest()
  {
    String title = "Fortnite";
    Console console = new Console("PlayStation", "4");
    PlayTime playTime = new PlayTime(0, 2);
    Genre[] genres = {Genre.ADVENTURE, Genre.ACTION};
    VideoGame videoGame = new VideoGame(title, console, playTime, genres);
    assertEquals("Fortnite (PlayStation 4, 2,00 timer, ADVENTURE, ACTION, 15-12-2026)",
        videoGame.toString());

    assertThrows(IllegalArgumentException.class, () -> {
      videoGame.setConsole(null);
    });
  }

  @Test
  public void setPlayTimeTest()
  {
    String title = "Fortnite";
    Console console = new Console("PlayStation", "4");
    PlayTime playTime = new PlayTime(0, 2);
    Genre[] genres = {Genre.ADVENTURE, Genre.ACTION};
    VideoGame videoGame = new VideoGame(title, console, playTime, genres);
    assertEquals("Fortnite (PlayStation 4, 2,00 timer, ADVENTURE, ACTION, 15-12-2026)",
        videoGame.toString());

    videoGame.setPlayTime(new PlayTime(0, 0));
    assertEquals("0,00 timer", videoGame.getPlaytime().toString());
  }

  @Test
  public void setPlayTimeToNullTest()
  {
    String title = "Fortnite";
    Console console = new Console("PlayStation", "4");
    PlayTime playTime = new PlayTime(0, 2);
    Genre[] genres = {Genre.ADVENTURE, Genre.ACTION};
    VideoGame videoGame = new VideoGame(title, console, playTime, genres);
    assertEquals("Fortnite (PlayStation 4, 2,00 timer, ADVENTURE, ACTION, 15-12-2026)",
        videoGame.toString());

    assertThrows(IllegalArgumentException.class, () -> {
      videoGame.setPlayTime(null);
    });
  }

  public void setGenreTest()
  {
    String title = "Fortnite";
    Console console = new Console("PlayStation", "4");
    PlayTime playTime = new PlayTime(0, 2);
    Genre[] genres = {Genre.ADVENTURE, Genre.ACTION};
    VideoGame videoGame = new VideoGame(title, console, playTime, genres);
    assertEquals("Fortnite (PlayStation 4, 2,00 timer, ADVENTURE, ACTION, 15-12-2026)",
        videoGame.toString());

    videoGame.setGenres(new Genre[] {Genre.ACTION, Genre.FIGHTING});
    assertEquals("ACTION, FIGHTING", videoGame.genretoString(genres));

    assertThrows(IllegalArgumentException.class, () -> {
      videoGame.setGenres(null);
    });
  }

  @Test
  public void GenreArrayTest()
  {
    String title = "Fortnite";
    Console console = new Console("PlayStation", "4");
    PlayTime playTime = new PlayTime(0, 2);
    Genre[] genres = {Genre.ADVENTURE};
    VideoGame videoGame = new VideoGame(title, console, playTime, genres);

    assertThrows(IllegalArgumentException.class, () ->
    { videoGame.setGenres(
        new Genre[] {Genre.ADVENTURE, Genre.ACTION, Genre.FIGHTING, Genre.MISC,
            Genre.PLATFORM, Genre.PUZZLE, Genre.RACING, Genre.RPG,
            Genre.SHOOTER, Genre.SIMULATION, Genre.SPORTS, Genre.STRATEGY,
            Genre.ACTION});
    });
  }
}