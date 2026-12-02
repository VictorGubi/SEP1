package Model;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Comparator;

public class MyDate implements Comparable<MyDate>
{
  private int day;
  private int month;
  private int year;

  public MyDate()
  {
    this.day = LocalDate.now().getDayOfMonth();
    this.month = LocalDate.now().getMonthValue();
    this.year = LocalDate.now().getYear();
  }
  public MyDate(int day, int month, int year)
  {
    if (month > 12 || month < 1)
    {
      throw new IllegalArgumentException("Month cannot be above 12 or under 1");
    }
    if (year < 0)
    {
      throw new IllegalArgumentException("Year cannot be negative number");
    }
    if (month == 1 || month == 3 || month == 5 || month == 7 || month == 8 || month == 10 || month == 12)
    {
      if (day > 31 || day < 1)
      {
        throw new IllegalArgumentException("This month only has 31 days");
      }
    }
    else if (month == 4 || month == 6 || month == 9 || month == 11)
    {
      if (day > 30 || day < 1)
      {
        throw new IllegalArgumentException("This month only has 30 days");
      }
    }
    else
    {
      if (day > 28 || day < 1)
      {
        throw new IllegalArgumentException("This month only has 28 days");
      }
    }

    this.day = day;
    this.month = month;
    this.year = year;
  }
  public int getDay()
  {
    return day;
  }
  public int getMonth()
  {
    return month;
  }
  public int getYear()
  {
    return year;
  }
  public MyDate copy()
  {
    return new MyDate(this.day, this.month, this.year);
  }
  @Override public boolean equals(Object obj)
  {
    if (obj == null || obj.getClass() != getClass())
    {
      return false;
    }
    MyDate other = (MyDate) obj;
    return day == other.day && month == other.month && year == other.year;
  }
  @Override public String toString()
  {
    return String.format("%02d:%02d:%02d", day, month, year);
  }

  @Override public int compareTo(MyDate other)
  {
    if(year != other.year) return Integer.compare(year, other.year);
    if(month != other.month) return Integer.compare(month, other.month);
    return Integer.compare(day, other.day);
  }
}
