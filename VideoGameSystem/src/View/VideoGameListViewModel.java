package View;

import Mediator.VideoGameSystem;
import Mediator.VideoGameSystemModel;
import Model.VideoGame;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.ArrayList;
import java.util.Collections;

public class VideoGameListViewModel
{
  private VideoGameSystemModel model;
  private ObservableList<VideoGameViewModel> list;

  public VideoGameListViewModel(VideoGameSystemModel model)
  {
    if(model == null)
    {
      throw new IllegalArgumentException("model cannot be null");
    }
    this.model = model;
    this.list = FXCollections.observableArrayList();
    update();
  }

  public ObservableList<VideoGameViewModel> getList()
  {
    return list;
  }

  public void update()
  {
    sortByName(true);
  }

  public void sortByName(boolean ascending)
  {
    fill(model.sortVideoGamesByName(), ascending);
  }

  public void sortByPlayTime(boolean ascending)
  {
    fill(model.sortVideoGamesByPlayTime(), ascending);
  }

  public void sortByDateAdded(boolean ascending)
  {
    fill(model.sortVideoGamesByDateAdded(), ascending);
  }

  private void fill(ArrayList<VideoGame> videoGames, boolean ascending)
  {
    if (!ascending)
    {
      Collections.reverse(videoGames);
    }
    list.clear();
    for (VideoGame videoGame : videoGames)
    {
      list.add(new VideoGameViewModel(videoGame));
    }
  }
  public void add(VideoGame videoGame)
  {
    model.addVideoGame(videoGame);
    update();
  }
  public void remove(VideoGame videoGame)
  {
    model.removeVideoGame(videoGame);
    update();
    System.out.println("remove: " + videoGame);
  }
}
