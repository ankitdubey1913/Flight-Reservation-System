import java.util.*;

public class Menu {
    public static void Run() {
        boolean exit = false;
        Scanner sc = new Scanner(System.in);
        Flightutil util = new Flightutil();

        while (!exit) {
            System.out.println("press 1 :add flight\npress 2:show all\npress 3 for exit");
            String str = sc.nextLine();

            switch (str) {
                case "1":
                    util.Addflight();
                    break;

                case "2":
                    util.ShowAll();
                    break;

                case "3":
                    exit = true;
                    break;

                default:
                    System.out.print("invalid input");
                    break;
            }
        }
    }

}
