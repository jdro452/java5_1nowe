import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;



class Main {
  public static void main(String[] args) {
    try (Scanner scanner = new Scanner(System.in)) {
      Service s = new Service();
      boolean running = true;

      while (running) {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Dodaj studenta");
        System.out.println("2. Wypisz liste studentow");
        System.out.println("3. Wyszukaj studenta po numerze albumu");
        System.out.println("4. Usun studenta po numerze albumu");
        System.out.println("5. Zaktualizuj wiek studenta");
        System.out.println("0. Wyjscie");

        System.out.print("Wybierz opcje: ");
        int wyb = Integer.parseInt(scanner.nextLine().trim());

        switch (wyb) {
          case 1:
            System.out.println("Podaj dane nowego studenta:");
            System.out.print("Numer albumu: ");
            String albumNumber = scanner.nextLine().trim();
            System.out.print("Imie: ");
            String imie = scanner.nextLine().trim();
            if(imie.isBlank()){
              throw new IllegalArgumentException(
                "Imie nie moze byc puste"
              ); 
            }
            System.out.print("Nazwisko: ");
            String nazwisko = scanner.nextLine().trim();
            if(nazwisko.isBlank()){
              throw new IllegalArgumentException(
                "Nazwisko nie moze byc puste"
              );
            }
            System.out.print("Wiek: ");
            int wiek = Integer.parseInt(scanner.nextLine().trim());
            if(wiek<16 || wiek>100){
              throw new IllegalArgumentException(
                "niepoprawny wiek"
              );
            }
            System.out.print("Data urodzenia (YYYY-MM-DD): ");
            String date = scanner.nextLine().trim();




            try {
              s.addStudent(new Student(albumNumber, imie, nazwisko, wiek, date));
              System.out.println("Dodano studenta.");
            //  LocalDate Date = LocalDate.parse("2000-02-29");
            } catch (IllegalArgumentException e) {
              System.out.println("Blad: " + e.getMessage());
              
            }
            
            break;

          case 2:
            ArrayList<Student> students = s.getStudents();
            if (students.isEmpty()) {
              System.out.println("Baza danych jest pusta.");
            } else {
              for (Student current : students) {
                System.out.println(current.ToString());
              }
            }
            break;

          case 3:
            System.out.print("Podaj numer albumu studenta: ");
            String queryAlbum = scanner.nextLine().trim();
            Student found = s.findStudentByAlbumNumber(queryAlbum);
            if (found != null) {
              System.out.println("Znaleziono: " + found.ToString());
            } else {
              System.out.println("Nie znaleziono studenta o podanym numerze albumu.");
            }
            break;

          case 4:
            System.out.print("Podaj numer albumu studenta do usuniecia: ");
            String delAlbum = scanner.nextLine().trim();
            if (s.removeStudent(delAlbum)) {
              System.out.println("Usunieto studenta.");
            } else {
              System.out.println("Nie znaleziono studenta o podanym numerze albumu.");
            }
            break;

          case 5:
            System.out.print("Podaj numer albumu studenta: ");
            String updAlbum = scanner.nextLine().trim();
            Student existing = s.findStudentByAlbumNumber(updAlbum);
            if (existing == null) {
              System.out.println("Nie znaleziono studenta o podanym numerze albumu.");
            } else {
              System.out.println("Aktualne dane: " + existing.ToString());
              System.out.print("Podaj nowy wiek: ");
              int newAge = Integer.parseInt(scanner.nextLine().trim());
              if (s.updateStudentAge(updAlbum, newAge)) {
                System.out.println("Zaktualizowano wiek studenta.");
              }
            }
            break;

          case 0:
            running = false;
            System.out.println("Koniec programu.");
            break;

          default:
            System.out.println("Nieprawidlowa opcja.");
            break;
        }
      }
    } catch (IOException e) {
      System.out.println("Blad obslugi pliku: " + e.getMessage());
    }
  }
}