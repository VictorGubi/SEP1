package Model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.stream.Collectors;

public class VideoGameList
{
  private ArrayList<VideoGame> videoGames;

  public VideoGameList()
  {
    this.videoGames = new ArrayList<>();
  }
  public void addVideoGame(VideoGame videoGame)
  {
    videoGames.add(videoGame);
  }
  public void removeVideoGame(VideoGame videoGame)
  {
    videoGames.remove(videoGame);
    for (VideoGame g : videoGames)
    {
      System.out.println(g.getTitle()
          + " | samme objekt: " + (g == videoGame)
          + " | g.equals(g): " + g.equals(g));
    }
  }
  public void clear()
  {
    videoGames.clear();
  }
  public VideoGame get(int index)
  {
    return videoGames.get(index);
  }
  public int size()
  {
    return videoGames.size();
  }
  public ArrayList<VideoGame> sortVideoGamesByDateAdded()
  {
    return videoGames.stream()
        .sorted(Comparator.comparing(VideoGame::getDateAdded))
        .collect(Collectors.toCollection(ArrayList::new));
  }
  public ArrayList<VideoGame> sortVideoGamesByPlayTime()
  {
    return videoGames.stream()
        .sorted(Comparator.comparingInt(videoGames -> videoGames.getPlaytime().getPlayTimeInMinutes()))
        .collect(Collectors.toCollection(ArrayList::new));
  }
  public ArrayList<VideoGame> sortByVideoGamesByName()
  {
    return videoGames.stream()
        .sorted(Comparator.comparing(VideoGame::getTitle, String.CASE_INSENSITIVE_ORDER))
        .collect(Collectors.toCollection(ArrayList::new));
  }
  public ArrayList<VideoGame> getVideoGamesByGenres(Genre genre)
  {
    ArrayList<VideoGame> genreList = new ArrayList<>();
    for(VideoGame videoGame : videoGames)
    {
      for (Genre videoGameGenre : videoGame.getGenres())
      {
        if(videoGameGenre.equals(genre))
        {
          genreList.add(videoGame);
          break;
        }
      }
    }
    return genreList;
  }
  public ArrayList<VideoGame> getVideoGamesByConsole(Console console)
  {
    ArrayList<VideoGame> consoleList = new ArrayList<>();
    for (VideoGame videoGame : videoGames)
    {
      if(videoGame.getConsole().equals(console))
      {
        consoleList.add(videoGame);
      }
    }
    return consoleList;
  }
  public int getNumberOfVideoGames()
  {
    return videoGames.size();
  }
  public void updatePlaytime(String title, Console console, int hour, int minute)
  {
    for(VideoGame videoPlay : videoGames)
    {
      if(videoPlay.getTitle().equals(title) && videoPlay.getConsole().equals(console))
      {
        PlayTime p1 = new PlayTime(minute, hour);
        videoPlay.setPlayTime(p1);
      }
    }
  }
  public void updateGenres(String title, Console console, Genre[] genres)
  {
    for(VideoGame videoGenre : videoGames)
    {
      if (videoGenre.getTitle().equals(title) && videoGenre.getConsole()
          .equals(console))
      {
        videoGenre.setGenres(genres);
      }
    }
  }
  public void setVideoGame(VideoGame videoGame, String title, Console console, PlayTime playTime, Genre[] genres)
  {
    for (VideoGame editVideoGame : videoGames)
    {
      if (editVideoGame.equals(videoGame))
      {
        editVideoGame.setTitle(title);
        editVideoGame.setConsole(console);
        editVideoGame.setPlayTime(playTime);
        editVideoGame.setGenres(genres);
      }
    }
  }

  @Override public String toString()
  {
    String result = "";
    for (VideoGame videoGame : videoGames)
    {
      result += videoGame + "\n";
    }
    return result;
  }
}
