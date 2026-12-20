import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;

public class Service {

  public void addStudent(Student student) throws IOException {
    var f = new FileWriter("db.txt", true);
    var b = new BufferedWriter(f);
    b.append(student.ToString());
    b.newLine();
    b.close();
  }

  public Collection<Student> getStudents() throws IOException {
    var ret = new ArrayList<Student>();
    File file = new File("db.txt");
    if (!file.exists()) {
      return ret;
    }
    var f = new FileReader(file);
    var reader = new BufferedReader(f);
    String line;
    while ((line = reader.readLine()) != null) {
      if (!line.trim().isEmpty()) {
        ret.add(Student.Parse(line));
      }
    }
    reader.close();
    return ret;
  }

  public Student findStudentByName(String name) throws IOException {
    for (Student student : getStudents()) {
      if (student.GetName().equalsIgnoreCase(name)) {
        return student;
      }
    }
    return null;
  }

  public boolean removeStudent(String name, String sname) throws IOException {
    var students = getStudents();
    var remaining = new ArrayList<Student>();
    boolean removed = false;

    for (Student student : students) {
      if (student.GetName().equalsIgnoreCase(name) && student.GetSname().equalsIgnoreCase(sname)) {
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

  public boolean updateStudentAge(String name, String sname, int newAge) throws IOException {
    var students = getStudents();
    boolean updated = false;

    for (Student student : students) {
      if (student.GetName().equalsIgnoreCase(name) && student.GetSname().equalsIgnoreCase(sname)) {
        student.SetAge(newAge);
        updated = true;
      }
    }

    if (updated) {
      saveAllStudents(students);
    }
    return updated;
  }

  private void saveAllStudents(Collection<Student> students) throws IOException {
    var f = new FileWriter("db.txt", false);
    var b = new BufferedWriter(f);
    for (Student student : students) {
      b.write(student.ToString());
      b.newLine();
    }
    b.close();
  }
}