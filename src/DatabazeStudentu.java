import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DatabazeStudentu {
    List<Student> studenti = new ArrayList<Student>();
    public void addStudent() throws InvalidAvarageExeption {
        Scanner input = new Scanner(System.in);
        System.out.println("Zadej id studenta");
        int id = input.nextInt();
        input.nextLine();
        System.out.println("Zadej jmeno studenta");
        String jmeno = input.nextLine();
        System.out.println("Zadej prumer studenta");
        double prumer = input.nextDouble();
        input.nextLine();
        Student student = new Student(id, jmeno, prumer);
        for (int i = 0; i < studenti.size(); i++) {
            if (id == studenti.get(i).getId()) {
                throw new DuplicateStudentExeption("tohle id uz existuje");
            }
        }
        studenti.add(student);
    }
    public void findStudent(){
        Scanner input = new Scanner(System.in);
        System.out.println("Zadej id studenta");
        int id = input.nextInt();
        for (int i = 0; i < studenti.size(); i++) {
            if (id == studenti.get(i).getId()) {
               System.out.println("Student se nasel: "+studenti.get(i).toString());
            }
            else throw new StudentNotFound("toto id neexistuje");
        }
    }
}
