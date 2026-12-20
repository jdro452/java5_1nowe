import java.io.IOException;
import java.util.Scanner;

class Main {
  public static void main(String[] args) {
    try (Scanner scanner = new Scanner(System.in)) {
      Service s = new Service();

      System.out.println("1. dodaj studenta");
      System.out.println("2. wypisz liste studentow");
      System.out.println("3. wyszukaj studenta");
      System.out.println("4. usun studenta");
      System.out.println("5. zaktualizuj dane studenta");
      System.out.print("Wybierz opcje: ");
      int wyb = scanner.nextInt();

      switch (wyb) {
        case 1:
          System.out.println("Podaj dane nowego studenta:");
          System.out.print("Imie: ");
          String imie = scanner.next();
          System.out.print("Nazwisko: ");
          String nazwisko = scanner.next();
          System.out.print("Wiek: ");
          int wiek = scanner.nextInt();
          System.out.print("Data urodzenia (np. 2004-05-12): ");
          String date = scanner.next();
          s.addStudent(new Student(imie, nazwisko, wiek, date));
          System.out.println("Dodano studenta.");
          break;

        case 2:
          var students = s.getStudents();
          for (Student current : students) {
            System.out.println(current.ToString());
          }
          break;

        case 3:
          System.out.print("Podaj imie studenta: ");
          String query = scanner.next();
          Student found = s.findStudentByName(query);
          if (found != null) {
            System.out.println("Znaleziono: " + found.ToString());
          } else {
            System.out.println("Nie znaleziono.");
          }
          break;

        case 4:
          System.out.print("Podaj imie studenta do usuniecia: ");
          String delName = scanner.next();
          System.out.print("Podaj nazwisko studenta do usuniecia: ");
          String delSname = scanner.next();
          if (s.removeStudent(delName, delSname)) {
            System.out.println("Usunieto studenta.");
          } else {
            System.out.println("Nie znaleziono studenta o podanych danych.");
          }
          break;

        case 5:
          System.out.print("Podaj imie studenta: ");
          String updName = scanner.next();
          System.out.print("Podaj nazwisko studenta: ");
          String updSname = scanner.next();
          System.out.print("Podaj nowy wiek: ");
          int newAge = scanner.nextInt();
          if (s.updateStudentAge(updName, updSname, newAge)) {
            System.out.println("Zaktualizowano wiek studenta.");
          } else {
            System.out.println("Nie znaleziono studenta o podanych danych.");
          }
          break;

        default:
          System.out.println("Nieprawidlowa opcja.");
          break;
      }
    } catch (IOException e) {
      System.out.println("Blad obslugi pliku: " + e.getMessage());
    }
  }
}