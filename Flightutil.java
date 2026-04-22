import java.util.*;
public class Flightutil{
    List<Flight> flights = new ArrayList<>();
    Scanner sc=new Scanner(System.in);

    public void Addflight(){
        System.out.println("enter flight name and flight id and also the total seat");
        String name =sc.nextLine();
        String id=sc.nextLine();
        int seat=Integer.parseInt(sc.nextLine());
        
        Flight f=new Flight(name,id,seat);
        flights.add(f);
    }

    public void ShowAll(){
        for(var f:flights){
            f.display();
            System.out.println("--------------------------------------");
        }
    }
}