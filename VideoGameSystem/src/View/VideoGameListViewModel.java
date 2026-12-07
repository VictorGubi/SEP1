package View;

import Mediator.VideoGameSystem;
import Mediator.VideoGameSystemModel;
import Model.VideoGame;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.ArrayList;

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
  }

  public ObservableList<VideoGameViewModel> getList()
  {
    return list;
  }

  public void update()
  {
    list.clear();
    ArrayList<VideoGame> videoGames = model.sortVideoGamesByName();
    for(VideoGame videoGame : videoGames)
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
  }
}
