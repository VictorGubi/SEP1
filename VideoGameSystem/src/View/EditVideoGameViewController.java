package View;

import Mediator.VideoGameSystemModel;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.layout.Region;

public class EditVideoGameViewController
{
  @FXML private TextField titleTextField;
  @FXML private TextField consoleTextField;
  @FXML private TextField playTimeTextField;
  @FXML private TextField genresTextField;
  private Region root;
  private ViewHandler viewHandler;
  private VideoGameSystemModel model;
  private ViewState state;

  public EditVideoGameViewController()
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
    titleTextField.setText("");
    consoleTextField.setText("");
    playTimeTextField.setText("");
    genresTextField.setText("");
  }

  public Region getRoot()
  {
    return root;
  }
}