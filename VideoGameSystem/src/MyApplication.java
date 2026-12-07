import Mediator.VideoGameSystem;
import Mediator.VideoGameSystemJSONFile;
import Mediator.VideoGameSystemModel;
import javafx.application.Application;
import javafx.stage.Stage;
import View.ViewHandler;

public class MyApplication extends Application
{
  public void start(Stage primaryStage)
  {
    VideoGameSystemModel model = new VideoGameSystem(new VideoGameSystemJSONFile());
    model.load();

    ViewHandler view = new ViewHandler(model);
    view.start(primaryStage);
    System.out.println(System.getProperty("user.dir"));
  }
}