import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Service {

  private static final String DB_FILE = "db.txt";

  public void addStudent(Student student) throws IOException {
    if (findStudentByAlbumNumber(student.GetAlbumNumber()) != null) {
      throw new IllegalArgumentException("Student o podanym numerze albumu juz istnieje.");
    }
    try (BufferedWriter b = new BufferedWriter(new FileWriter(DB_FILE, true))) {
      b.append(student.ToString());
      b.newLine();
    }
  }

  public ArrayList<Student> getStudents() throws IOException {
    ArrayList<Student> ret = new ArrayList<>();
    File file = new File(DB_FILE);
    if (!file.exists()) {
      return ret;
    }
    try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
      String line;
      while ((line = reader.readLine()) != null) {
        if (!line.trim().isEmpty()) {
          ret.add(Student.Parse(line));
        }
      }
    }
    return ret;
  }

  public Student findStudentByAlbumNumber(String albumNumber) throws IOException {
    for (Student student : getStudents()) {
      if (student.GetAlbumNumber().equalsIgnoreCase(albumNumber)) {
        return student;
      }
    }
    return null;
  }

  public boolean removeStudent(String albumNumber) throws IOException {
    ArrayList<Student> students = getStudents();
    ArrayList<Student> remaining = new ArrayList<>();
    boolean removed = false;

    for (Student student : students) {
      if (student.GetAlbumNumber().equalsIgnoreCase(albumNumber)) {
        removed = true;
      } else {
        remaining.add(student);
      }
    }

    if (removed) {
      saveAllStudents(remaining);
    }
    return removed;
  }

  public boolean updateStudentAge(String albumNumber, int newAge) throws IOException {
    ArrayList<Student> students = getStudents();
    boolean updated = false;

    for (Student student : students) {
      if (student.GetAlbumNumber().equalsIgnoreCase(albumNumber)) {
        student.SetAge(newAge);
        updated = true;
      }
    }

    if (updated) {
      saveAllStudents(students);
    }
    return updated;
  }

  private void saveAllStudents(ArrayList<Student> students) throws IOException {
    try (BufferedWriter b = new BufferedWriter(new FileWriter(DB_FILE, false))) {
      for (Student student : students) {
        b.write(student.ToString());
        b.newLine();
      }
    }
  }
}