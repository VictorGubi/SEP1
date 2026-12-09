package View;

import Mediator.VideoGameSystemModel;
import Model.Genre;
import Model.PlayTime;
import Model.VideoGame;
import Model.Console;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.Region;

import java.util.Optional;

public class AddVideoGameViewController
{
  @FXML private TextField titleTextField;
  @FXML private TextField consoleTextField;
  @FXML private TextField playTimeTextField;
  @FXML private ComboBox<Genre> genresComboBox;
  private final ObservableList<Genre> selectedGenres = FXCollections.observableArrayList();
  @FXML private ListView<Genre> genresListView;
  @FXML private Button clearListViewButton;
  @FXML private TextField consoleModelTextField;
  @FXML private TextField hoursPlayTimeTextField;
  @FXML private TextField minutesPlayTimeTextField;
  private Region root;
  private ViewHandler viewHandler;
  private VideoGameSystemModel model;

  public AddVideoGameViewController()
  {
  }

  public void init(ViewHandler viewHandler, VideoGameSystemModel model, Region root)
  {
    this.viewHandler = viewHandler;
    this.model = model;
    this.root = root;

    genresComboBox.setItems(FXCollections.observableArrayList(Genre.values()));
    genresListView.setItems(selectedGenres);
    genresComboBox.setOnAction(e ->
    {
      Genre genre = genresComboBox.getValue();
      if (genre != null)
      {
        addGenreToListView(genre);
        Platform.runLater(() -> genresComboBox.setValue(null));
      }
    });
  }

  public void addGenreToListView(Genre genre)
  {
    if (!selectedGenres.contains(genre))
    {
      selectedGenres.add(genre);
    }
  }

  @FXML private void clearListView()
  {
    selectedGenres.clear();
  }


  public void reset()
  {
    selectedGenres.clear();
    titleTextField.setText("");
    consoleTextField.setText("");
    consoleModelTextField.setText("");
    hoursPlayTimeTextField.setText("");
    minutesPlayTimeTextField.setText("");
  }

  public Region getRoot()
  {
    return root;
  }

  @FXML
  private void videoGameSubmitButton()
  {
    try
    {
    String title = titleTextField.getText().trim();

    String consoleName = consoleTextField.getText().trim();
    String consoleModel = consoleModelTextField.getText().trim();
    Console console = new Console(consoleName, consoleModel);

    int hours;
    if (hoursPlayTimeTextField.getText().trim().isEmpty())
    {
      hours = 0;
    }
    else
    {
      hours = Integer.parseInt(hoursPlayTimeTextField.getText());
    }

    int minutes;
    if (minutesPlayTimeTextField.getText().trim().isEmpty())
    {
      minutes = 0;
    }
    else
    {
      minutes = Integer.parseInt(minutesPlayTimeTextField.getText());
    }

    PlayTime playTime = new PlayTime(minutes, hours);

    Genre[] genres = selectedGenres.toArray(new Genre[0]);

    model.addVideoGame(new VideoGame(title, console, playTime, genres));
    reset();
    viewHandler.openView("list");
    }
    catch (NumberFormatException e)
    {
      showError("Hours and minutes must be whole numbers.");
    }
    catch (IllegalArgumentException e)
    {
      showError(e.getMessage());
    }
  }

  @FXML
  private void videoGameCancelButton()
  {
    reset();
    viewHandler.openView("list");
  }


  private void showError(String message)
  {
    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setTitle("Invalid Input");
    alert.setHeaderText(message);
    alert.showAndWait();
  }
}