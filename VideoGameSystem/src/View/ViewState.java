package View;

import Model.VideoGame;

public class ViewState
{
  private VideoGame selectedVideoGame;

  public ViewState()
  {
    selectedVideoGame = null;
  }

  public VideoGame getSelectedVideoGame()
  {
    return selectedVideoGame;
  }

  public void setSelectedVideoGame(VideoGame videoGame)
  {
    this.selectedVideoGame = videoGame;
  }
}
