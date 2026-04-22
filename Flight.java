public class Flight {

    public String name;
    public String id;
    public int totalseat;
    public int bookedSeat;


    public Flight(String name, String id, int totalseat) {
        this.name = name;
        this.id = id;
        this.totalseat = totalseat;
        this.bookedSeat = 0;
    }

    public void display(){
        System.out.println("FlightName = "+name+"\nFlight Id = "+id+"\nTotalSeat = "+totalseat+"\nBookedSeat = "+bookedSeat);
    }
}