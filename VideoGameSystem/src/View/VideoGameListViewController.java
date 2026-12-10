package View;

import Mediator.VideoGameSystemModel;
import Model.Console;
import Model.Genre;
import Model.VideoGame;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Region;

import java.util.Optional;

public class VideoGameListViewController
{
  @FXML private TableView<VideoGameViewModel> videoGameListTable;
  @FXML private TableColumn<VideoGameViewModel, String> titleColumn;
  @FXML private TableColumn<VideoGameViewModel, String> consoleColumn;
  @FXML private TableColumn<VideoGameViewModel, String> playTimeColumn;
  @FXML private TableColumn<VideoGameViewModel, String> dateAddedColumn;
  @FXML private TableColumn<VideoGameViewModel, String> genresColumn;
  @FXML private Label totalGamesLabel;
  @FXML private Button addButton;
  @FXML private Button removeButton;
  @FXML private Button editButton;
  private Region root;
  private ViewHandler viewHandler;
  private VideoGameSystemModel model;
  private ViewState state;
  private VideoGameListViewModel viewModel;
  private boolean sorting = false;

  public VideoGameListViewController()
  {
  }

  public void init(ViewHandler viewHandler, VideoGameSystemModel model,
      Region root, ViewState state)
  {
    this.viewHandler = viewHandler;
    this.model = model;
    this.root = root;
    this.state = state;
    this.viewModel = new VideoGameListViewModel(model);

    titleColumn.setCellValueFactory(
        cellData -> cellData.getValue().getTitleProperty());
    consoleColumn.setCellValueFactory(
        cellData -> cellData.getValue().getConsoleProperty());
    playTimeColumn.setCellValueFactory(
        cellData -> cellData.getValue().getPlayTimeProperty());
    dateAddedColumn.setCellValueFactory(
        cellData -> cellData.getValue().getDateAddedProperty());
    genresColumn.setCellValueFactory(
        cellData -> cellData.getValue().getGenresProperty());

    videoGameListTable.setItems(viewModel.getList());

    consoleColumn.setSortable(false);
    genresColumn.setSortable(false);

    videoGameListTable.setOnSort(event ->
        videoGameListTable.getSelectionModel().clearSelection());

    videoGameListTable.setSortPolicy(table -> {
      if (sorting)
        return true;
      sorting = true;
      try
      {
        if (table.getSortOrder().isEmpty())
        {
          viewModel.update();
          return true;
        }
        TableColumn<VideoGameViewModel, ?> column = table.getSortOrder().get(0);
        boolean asc = column.getSortType() == TableColumn.SortType.ASCENDING;

        if (column == titleColumn)
          viewModel.sortByName(asc);
        else if (column == playTimeColumn)
          viewModel.sortByPlayTime(asc);
        else if (column == dateAddedColumn)
          viewModel.sortByDateAdded(asc);
        return true;
      }
      finally
      {
        sorting = false;
      }
    });
    updateTotalGames();
  }

  public void reset()
  {
    videoGameListTable.setItems(viewModel.getList());
    viewModel.update();
    updateTotalGames();
  }

  public Region getRoot()
  {
    return root;
  }

  @FXML private void updateTotalGames()
  {
    try
    {
      totalGamesLabel.setText("Total Games: " + model.getNumberOfVideoGames());
    }
    catch (Exception e)
    {
      totalGamesLabel.setText("Something went wrong: " + e.getMessage());
    }
  }

  @FXML private void removeButtonPressed()
  {
    VideoGameViewModel selected = videoGameListTable.getSelectionModel()
        .getSelectedItem();

    if (selected != null)
    {
      if (alertRemove())
      {
        viewModel.remove(selected.getVideoGame());
        updateTotalGames();
      }
    }
    else alertInformation();
  }

  @FXML private void addButtonPressed()
  {
    reset();
    viewHandler.openView("add");
  }

  @FXML private boolean alertInformation()
  {
    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    alert.setTitle("Information");
    alert.setHeaderText(
        "Please select an item in the table before pressing 'Remove'!");
    Optional<ButtonType> result = alert.showAndWait();
    return (result.get()==ButtonType.OK);
  }
  @FXML private boolean alertRemove()
  {
    VideoGameViewModel selected = videoGameListTable.getSelectionModel()
        .getSelectedItem();
    Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
    alert.setTitle("Confirmation");
    alert.setHeaderText(
        "Removing [" + videoGameListTable.getSelectionModel().getSelectedItem().getVideoGame().getTitle() + ": " +
            videoGameListTable.getSelectionModel().getSelectedItem().getVideoGame().getConsole().toString() +"] \n\nThis action cannot be undone\nAre you sure?");
    Optional<ButtonType> result = alert.showAndWait();
    return (result.isPresent()) && (result.get()==ButtonType.OK);
  }

  @FXML private boolean alertDeleteAll()
  {
    Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
    alert.setTitle("Confirmation");
    alert.setHeaderText(
        "Removing [ ALL VIDEO GAMES ] \n\nThis action cannot be undone\nAre you sure?");
    Optional<ButtonType> result = alert.showAndWait();
    return (result.isPresent()) && (result.get()==ButtonType.OK);
  }

  @FXML private void editButtonPressed()
  {
    VideoGameViewModel selected = videoGameListTable.getSelectionModel()
        .getSelectedItem();

    if (selected != null)
    {
      state.setSelectedVideoGame(selected.getVideoGame());
      viewHandler.openView("edit");
    }
  }

  @FXML
  private void filterVideoGameButtonPressed()
  {
    ComboBox<Genre> genreBox =
        new ComboBox<>(FXCollections.observableArrayList(Genre.values()));
    genreBox.setPromptText("Any genre");

    // the consoles that exist in your games, each only once
    ObservableList<Console> consoles = FXCollections.observableArrayList();
    for (VideoGame game : model.sortVideoGamesByName())
    {
      if (!consoles.contains(game.getConsole()))
      {
        consoles.add(game.getConsole());
      }
    }
    ComboBox<Console> consoleBox = new ComboBox<>(consoles);
    consoleBox.setPromptText("Any console");

    GridPane grid = new GridPane();
    grid.setHgap(10);
    grid.setVgap(10);
    grid.addRow(0, new Label("Genre:"), genreBox);
    grid.addRow(1, new Label("Console:"), consoleBox);

    ButtonType showAll = new ButtonType("Show all");
    Dialog<ButtonType> dialog = new Dialog<>();
    dialog.setTitle("Filter");
    dialog.getDialogPane().setContent(grid);
    dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, showAll, ButtonType.CANCEL);

    Optional<ButtonType> result = dialog.showAndWait();
    if (result.isPresent() && result.get() == ButtonType.OK)
    {
      viewModel.setFilter(genreBox.getValue(), consoleBox.getValue());
      videoGameListTable.setItems(viewModel.getFilteredList());
    }
    else if (result.isPresent() && result.get() == showAll)
    {
      reset();
    }
  }

  @FXML private void deleteAllButtonPressed()
  {
    if (alertDeleteAll())
    {
      model.clear();
      viewModel.update();
      updateTotalGames();
    }
  }
}