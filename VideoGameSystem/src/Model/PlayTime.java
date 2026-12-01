package Model;

public class PlayTime
{
  private int minutes;
  private int hours;

  public PlayTime(int minutes, int hours)
  {
    setPlayTime(minutes, hours);
  }
  public int getMinutes()
  {
    return minutes;
  }
  public int getHours()
  {
    return hours;
  }
  public void setPlayTime(int minutes, int hours)
  {
    if(minutes >= 60 || minutes < 0 || hours < 0)
    {
      throw new IllegalArgumentException("Time incorrect"+ hours + minutes);
    }
    this.minutes = minutes;
    this.hours = hours;
  }
  public PlayTime copy()
  {
    return new PlayTime(this.minutes, this.hours);
  }
  public int getPlayTimeInMinutes()
  {
  return hours * 60 + minutes;
  }
  @Override public boolean equals(Object obj)
  {
    if (obj == null || obj.getClass() != getClass())
    {
      return false;
    }
    PlayTime other = (PlayTime) obj;
    return minutes == other.minutes && hours == other.hours;
  }
  @Override public String toString()
  {
    return String.format("%.2f timer", hours + minutes / 60.0);
  }
}
