package View;

import Mediator.VideoGameSystemModel;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Region;
import javafx.stage.Stage;

public class ViewHandler
{
  private Scene currentScene;
  private Stage primaryStage;
  private ViewState state;
  private VideoGameListViewController videoGameListViewController;
  private AddVideoGameViewController addVideoGameViewController;
  private EditVideoGameViewController editVideoGameViewController;
  private VideoGameSystemModel model;

  public ViewHandler(VideoGameSystemModel model)
  {
    this.model = model;
    this.currentScene = new Scene(new Region());
    this.state = new ViewState();
  }

  public void start(Stage primaryStage)
  {
    this.primaryStage = primaryStage;
    openView("list");
  }

  public void openView(String id)
  {
    Region root = null;
    switch (id)
    {
      case "list":
        root = loadVideoGameListView("VideoGameListView.fxml", state);
        break;
      case "add":
        root = loadAddVideoGameView("AddVideoGameView.fxml", state);
        break;
      case "edit":
        root = loadEditVideoGameView("EditVideoGameView.fxml", state);
        break;
    }
    currentScene.setRoot(root);
    primaryStage.setScene(currentScene);
    primaryStage.setTitle("Video Game System");
    primaryStage.sizeToScene();
    primaryStage.show();
  }

  public void closeView()
  {
    primaryStage.close();
  }

  private Region loadVideoGameListView(String fxmlFile, ViewState state)
  {
    if (videoGameListViewController == null)
    {
      try
      {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource(fxmlFile));
        Region root = loader.load();
        videoGameListViewController = loader.getController();
        videoGameListViewController.init(this, model, root, state);
        }
      catch (Exception e)
      {
        e.printStackTrace();
      }
    }
    else
    {
      videoGameListViewController.reset();
    }
    return videoGameListViewController.getRoot();
  }

  private Region loadAddVideoGameView(String fxmlFile, ViewState state)
  {
    if (addVideoGameViewController == null)
    {
      try
      {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource(fxmlFile));
        Region root = loader.load();
        addVideoGameViewController = loader.getController();
        addVideoGameViewController.init(this, model, root);
      }
      catch (Exception e)
      {
        e.printStackTrace();
      }
    }
    else
    {
      addVideoGameViewController.reset();
    }
    return addVideoGameViewController.getRoot();
  }

  private Region loadEditVideoGameView(String fxmlFile, ViewState state)
  {
    if (editVideoGameViewController == null)
    {
      try
      {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource(fxmlFile));
        Region root = loader.load();
        editVideoGameViewController = loader.getController();
        editVideoGameViewController.init(this, model, root, state);
      }
      catch (Exception e)
      {
        e.printStackTrace();
      }
    }
    else
    {
      editVideoGameViewController.reset();
    }
    return editVideoGameViewController.getRoot();
  }
}
