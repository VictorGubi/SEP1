package Mediator;

import Model.*;

import java.util.ArrayList;

public class VideoGameSystem implements VideoGameSystemModel
{
  private VideoGameList videoGameList;
  private VideoGameSystemPersistence persistence;

  public VideoGameSystem(VideoGameSystemPersistence persistence)
  {
    if(persistence == null)
    {
      throw new IllegalArgumentException("Persistence cannot be null");
    }
    this.persistence = persistence;
    videoGameList = new VideoGameList();
  }

  public void save()
  {
    persistence.save(videoGameList);
  }

  public void load()
  {
    videoGameList = persistence.load();
  }

  @Override public void addVideoGame(VideoGame videoGame)
  {
    videoGameList.addVideoGame(videoGame);
    save();
  }

  @Override public void removeVideoGame(VideoGame videoGame)
  {
    videoGameList.removeVideoGame(videoGame);
    save();
  }

  @Override public ArrayList<VideoGame> sortVideoGamesByDateAdded()
  {
    return videoGameList.sortVideoGamesByDateAdded();
  }

  @Override public ArrayList<VideoGame> sortVideoGamesByPlayTime()
  {
    return videoGameList.sortVideoGamesByPlayTime();
  }

  @Override public ArrayList<VideoGame> sortVideoGamesByName()
  {
    return videoGameList.sortByVideoGamesByName();
  }

  @Override public ArrayList<VideoGame> getVideoGamesByGenre(Genre genre)
  {
    return videoGameList.getVideoGamesByGenres(genre);
  }

  @Override public ArrayList<VideoGame> getVideoGamesByConsole(Console console)
  {
    return videoGameList.getVideoGamesByConsole(console);
  }

  @Override public void clear()
  {
    videoGameList.clear();
  }

  @Override public int getAllVideoGames()
  {
    return videoGameList.getNumberOfVideoGames();
  }

  @Override public void updatePlayTime(String title,Console console, int hour,
      int minute)
  {
    videoGameList.updatePlaytime(title, console, hour, minute);
    save();
  }

  @Override public void updateGenre(String title, Console console, Genre[] genres)
  {
    videoGameList.updateGenres(title, console, genres);
    save();
  }

  @Override public void setVideoGame(VideoGame videoGame, String title, Console console, PlayTime playTime, Genre[] genres)
  {
    videoGameList.setVideoGame(videoGame, title, console, playTime, genres);
    save();
  }

  @Override public int getNumberOfVideoGames()
  {
    return videoGameList.getNumberOfVideoGames();
  }
}
