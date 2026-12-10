package View;

import Mediator.VideoGameSystem;
import Mediator.VideoGameSystemModel;
import Model.Console;
import Model.Genre;
import Model.VideoGame;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;

import java.util.ArrayList;
import java.util.Collections;

public class VideoGameListViewModel
{
  private VideoGameSystemModel model;
  private ObservableList<VideoGameViewModel> list;
  private FilteredList<VideoGameViewModel> filteredList;

  public VideoGameListViewModel(VideoGameSystemModel model)
  {
    if(model == null)
    {
      throw new IllegalArgumentException("model cannot be null");
    }
    this.model = model;
    this.list = FXCollections.observableArrayList();
    filteredList = new FilteredList<>(list, vm -> true);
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

  public FilteredList<VideoGameViewModel> getFilteredList()
  {
    return filteredList;
  }

  public void setFilter(Genre genre, Console console)
  {
    filteredList.setPredicate(viewModel ->
    {
      // Hent selve spillet ud af rækken
      VideoGame game = viewModel.getVideoGame();

      // Tjek genre (hvis der er valgt en)
      if (genre != null)
      {
        boolean hasGenre = false;
        for (Genre g : game.getGenres())
        {
          if (g == genre)
          {
            hasGenre = true;
          }
        }
        if (!hasGenre)
        {
          return false;   // spillet har ikke genren -> skjul det
        }
      }

      // Tjek konsol (hvis der er valgt en)
      if (console != null)
      {
        if (!game.getConsole().equals(console))
        {
          return false;   // forkert konsol -> skjul det
        }
      }

      // Spillet bestod alle de tjek, der var valgt -> vis det
      return true;
    });
  }
}
