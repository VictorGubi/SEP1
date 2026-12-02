package Mediator;

import Model.VideoGameList;

public interface VideoGameSystemPersistence
{
  void save(VideoGameList videoGameList);
  VideoGameList load();
}
