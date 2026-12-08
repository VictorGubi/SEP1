package View;

import Mediator.VideoGameSystemModel;
import Model.Genre;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.Region;

public class AddVideoGameViewController
{
  @FXML private TextField titleTextField;
  @FXML private TextField consoleTextField;
  @FXML private TextField playTimeTextField;
  @FXML private ComboBox<Genre> genresComboBox;
  private final ObservableList<Genre> SELECTED_GENRES = FXCollections.observableArrayList();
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
    genresListView.setItems(SELECTED_GENRES);
    genresComboBox.setOnAction(e ->
    {
      Genre genre = genresComboBox.getValue();
      if (genre != null)
      {
        addGenreToListView(genre);
        genresComboBox.setValue(null);
      }
    });
  }

  public void addGenreToListView(Genre genre)
  {
    if (!SELECTED_GENRES.contains(genre))
    {
      SELECTED_GENRES.add(genre);
    }
  }

  @FXML private void clearListView()
  {
    SELECTED_GENRES.clear();
  }


  public void reset()
  {
    SELECTED_GENRES.clear();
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

  }

  @FXML
  private void videoGameCancelButton()
  {
    reset();
    viewHandler.openView("list");
  }
}