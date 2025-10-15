import java.util.Scanner;
public class Main {
    public static void main(String[] args) throws InvalidAvarageExeption {
        Scanner sc = new Scanner(System.in);
        DatabazeStudentu databaze =  new DatabazeStudentu();
        boolean power = true;
        while (power==true) {
            System.out.println("-------MENU--------");
            System.out.println("1. Pridej Studenta");
            System.out.println("2. Najdi Studenta");
            System.out.println("3. Ukonci Program");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    databaze.addStudent();
                    break;
                case 2:
                    databaze.findStudent();
                    break;
                case 3:
                    System.out.println("Ukoncuji Program");
                    power = false;
                    break;
            }
        }

    }
}
