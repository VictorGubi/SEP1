package View;

import Mediator.VideoGameSystemModel;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.Region;

public class VideoGameListViewController
{
  @FXML private TableView<VideoGameViewModel> videoGameListTable;
  @FXML private TableColumn<VideoGameViewModel, String> titleColumn;
  @FXML private TableColumn<VideoGameViewModel, String> consoleColumn;
  @FXML private TableColumn<VideoGameViewModel, String> playTimeColumn;
  @FXML private TableColumn<VideoGameViewModel, String> dateAddedColumn;
  @FXML private TableColumn<VideoGameViewModel, String> genresColumn;
  private Region root;
  private ViewHandler viewHandler;
  private VideoGameSystemModel model;
  private ViewState state;

  public VideoGameListViewController()
  {
  }

  public void init(ViewHandler viewHandler, VideoGameSystemModel model, Region root, ViewState state)
  {
    this.viewHandler = viewHandler;
    this.model = model;
    this.root = root;
  }

  public void reset()
  {
    titleColumn.setCellValueFactory(cellData -> cellData.getValue().getTitleProperty());
    consoleColumn.setCellValueFactory(cellData -> cellData.getValue().getConsoleProperty());
    playTimeColumn.setCellValueFactory(cellData -> cellData.getValue().getPlayTimeProperty());
    dateAddedColumn.setCellValueFactory(cellData -> cellData.getValue().getDateAddedProperty());
    genresColumn.setCellValueFactory(cellData -> cellData.getValue().getGenresProperty());
  }

  public Region getRoot()
  {
    return root;
  }
}