public class Student {

  private String albumNumber;
  private String Name;
  private String Sname;
  private int Age;
  private String Date;

  public Student(String albumNumber, String name, String sname, int age, String date) {
    this.albumNumber = albumNumber;
    Name = name;
    Sname = sname;
    Age = age;
    Date = date;
  }

  public String GetAlbumNumber() { return albumNumber; }
  public String GetName() { return Name; }
  public String GetSname() { return Sname; }
  public int GetAge() { return Age; }
  public String GetDate() { return Date; }

  public void SetAge(int age) { Age = age; }

  public String ToString() {
    return albumNumber + " " + Name + " " + Sname + " " + Integer.toString(Age) + " " + Date;
  }

  public static Student Parse(String str) {
    String[] data = str.split(" ", -1);
    if (data.length != 5) {
      return new Student("Parse Error", "Parse Error", "Parse Error", -1, "Parse Error");
    }
    try {
      return new Student(data[0], data[1], data[2], Integer.parseInt(data[3]), data[4]);
    } catch (NumberFormatException e) {
      return new Student("Parse Error", "Parse Error", "Parse Error", -1, "Parse Error");
    }
  }
}