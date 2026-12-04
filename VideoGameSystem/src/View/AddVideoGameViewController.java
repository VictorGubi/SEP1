package View;

import Mediator.VideoGameSystemModel;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.layout.Region;

public class AddVideoGameViewController
{
  @FXML private TextField titleTextField;
  @FXML private TextField consoleTextField;
  @FXML private TextField playTimeTextField;
  @FXML private TextField dateAddedTextField;
  @FXML private TextField genresTextField;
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
  }

  public void reset()
  {
    titleTextField.setText("");
    consoleTextField.setText("");
    playTimeTextField.setText("");
    dateAddedTextField.setText("");
    genresTextField.setText("");
  }

  public Region getRoot()
  {
    return root;
  }
}