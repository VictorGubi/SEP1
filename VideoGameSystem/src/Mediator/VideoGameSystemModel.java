package Mediator;

import Model.Console;
import Model.Genre;
import Model.PlayTime;
import Model.VideoGame;

import java.util.ArrayList;

public interface VideoGameSystemModel {
  void addVideoGame(VideoGame videoGame);
  void removeVideoGame(VideoGame videoGame);
  ArrayList<VideoGame> sortVideoGamesByDateAdded();
  ArrayList<VideoGame> sortVideoGamesByPlayTime();
  ArrayList<VideoGame> sortVideoGamesByName();
  ArrayList<VideoGame> getVideoGamesByGenre(Genre genre);
  ArrayList<VideoGame> getVideoGamesByConsole(Console console);
  void clear();
  int getAllVideoGames();
  void updatePlayTime(String title, Console console, int hour, int minute);
  void updateGenre(String title, Console console, Genre[] genres);
  void setVideoGame(VideoGame videoGame, String title, Console console, PlayTime playTime, Genre[] genres);
  int getNumberOfVideoGames();
  void save();
  void load();
}
