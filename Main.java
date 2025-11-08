import java.util.*;

class Train {
    private int trainId;
    private String name;
    private String source;
    private String destination;
    private int totalSeats;
    private int availableSeats;

    public Train(int trainId, String name, String source, String destination, int totalSeats) {
        this.trainId = trainId;
        this.name = name;
        this.source = source;
        this.destination = destination;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
    }

    public int getTrainId() {
        return trainId;
    }

    public void setTrainId(int trainId) {
        this.trainId = trainId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }

    public int getAvailable() {
        return availableSeats;
    }

    public void setAvailable(int available) {
        this.availableSeats = available;
    }
    public boolean bookSeats(int count)
    {
        if(count <= availableSeats)
        {
            availableSeats-=count;
            return true;
        }
        return false;
    }
    public void cancelSeats(int count)
    {
        availableSeats+=count;
    };
    @Override
    public String toString() {
        return trainId + " | "+name+" | "+source+ " -> "+destination+" Seats Available: "+availableSeats;
    };

}

class User{
    private String username;
    private String password;
    private String fullName;
    private String contact;

    public User(String username, String password, String fullName, String contact) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.contact = contact;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }
    @Override
    public String toString() {
        return fullName + " ("+username+")";
    }

}
 class Ticket {
    private int ticketId;
    private User user;
    private Train train;
    private int seatBooked;
    private static int counter=1001;

    public Ticket(User user, Train train, int seatBooked) {
        this.ticketId = counter++;
        this.user = user;
        this.train = train;
        this.seatBooked = seatBooked;
    }

    public int getTicketId() {
        return ticketId;
    }

    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Train getTrain() {
        return train;
    }

    public void setTrain(Train train) {
        this.train = train;
    }

    public int getSeatBooked() {
        return seatBooked;
    }

    public void setSeatBooked(int seatBooked) {
        this.seatBooked = seatBooked;
    }

    public static int getCounter() {
        return counter;
    }

    public static void setCounter(int counter) {
        Ticket.counter = counter;
    }

    @Override
    public String toString() {return "Ticket ID: "+ticketId +
            " | Train:"+train.getName()+" | Route:"+train.getSource()+" -> "+train.getDestination()+
            "| Seats: "+seatBooked+" | Booked By: "+user.getFullName();
    }
}
 class UserService{
    private Map<String,User> userMap =new HashMap<>();
     private User currentUser = null;

     public boolean registerUser(String username,String password,String fullName,String contact)
     {
         if(userMap.containsKey(username))
         {
             System.out.println("Username already taken, Please choose another");
             return false;
         }
         User user=new User(username,password,fullName,contact);
         userMap.put(username,user);
         System.out.println("Registration Successful!");
         return true;
     }
     public boolean loginUser(String username,String password)
     {
         if(!userMap.containsKey(username))
         {
             System.out.println("No User Found with this username");
             return false;
         }

         User user=userMap.get(username);
         if(!user.getPassword().equals(password))
         {
             System.out.println("Incorrect Password.");
             return false;
         }

         currentUser=user;
         System.out.println("Welcome : "+currentUser.getFullName() + "!");
         return true;

     }
     public void logOutUSer()
     {
         if(currentUser!=null)
         {
             System.out.println("Logged Out "+currentUser.getFullName());
         }
         currentUser=null;
     }
     public User getCurrentUser() {
         return currentUser;
     }

     public boolean isLoggedIn()
     {
         return currentUser!=null;
     }



 }
  class BookingService
 {
     private List<Train> trainList = new ArrayList<>();
     private List<Ticket> ticketList = new ArrayList<>();

     public BookingService()
     {
         trainList.add(new Train(101,"Rajdhani Express","Delhi","Nagpur",100));
         trainList.add(new Train(102,"Shatabdi Express","Delhi","Mumbai",60));
         trainList.add(new Train(103,"Durunto Express","Agra","Delhi",70));
         trainList.add(new Train(104,"vande Bharat Express","Delhi","Goa",100));
         trainList.add(new Train(105,"Intercity","Kolkata","Manali",90));
         trainList.add(new Train(106,"Tejas Express","Delhi","Bengaluru",80));
     }
     public List<Train> searchTrain(String source,String destination)
     {
         List<Train> res=new ArrayList<>();
         for(Train train:trainList)
         {
             if(train.getSource().equalsIgnoreCase(source) && train.getDestination().equalsIgnoreCase(destination))
             {
                 res.add(train);
             }
         }

         return res;
     }
     public Ticket bookTicket(User user,int trainId,int seatCount)
     {
         for(Train train:trainList)
         {
             if (train.getTrainId()==trainId)
             {
                 if(train.bookSeats(seatCount))
                 {
                     Ticket ticket=new Ticket(user,train,seatCount);
                     ticketList.add(ticket);
                     return ticket;
                 }
                 else {
                     System.out.println("No enough seats available");
                     return null;
                 }
             }
         }
         System.out.println("Train ID not found");
         return null;
     }
     public List<Ticket> getTicketByUser(User user)
     {
         List<Ticket> res=new ArrayList<>();
         for(Ticket ticket:ticketList)
         {
             if(ticket.getUser().getUsername().equalsIgnoreCase(user.getUsername()))
             {
                 res.add(ticket);
             }
         }
         return res;
     }
     public boolean cancelTicket(int ticketId,User user)
     {
         Iterator<Ticket> iterator= ticketList.listIterator();
         while(iterator.hasNext())
         {
             Ticket ticket=iterator.next();
             if(ticket.getTicketId()==ticketId &&
                     ticket.getUser().getUsername().equalsIgnoreCase(user.getUsername()))
             {
                 Train train=ticket.getTrain();
                 train.cancelSeats(ticket.getSeatBooked());
                 iterator.remove();
                 System.out.println("Ticket "+ticketId +" cancelled Successfully");
                 return true;
             }
         }

         System.out.println("Ticket not found or does not belong to current user");
         return false;
     }

     public void listAllTrains()
     {
         System.out.println("List of all trains:");
         for(Train train:trainList)
         {
             System.out.println(train);
         }
     }


 }

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private final Scanner scanner=new Scanner(System.in);
    private final UserService userService=new UserService();
    private final BookingService bookingService=new BookingService();

    public static void main(String[] args) {

        new Main().start();
    }

    public void start()
    {
        while(true)
        {
            System.out.println("\n-----Welcome to IRCTC APP-----");
            if(!userService.isLoggedIn())
            {
                System.out.println("1. Register:");
                System.out.println("2. Login:");
                System.out.println("3. Exit:");
                System.out.print("Enter Choice:");
                int choice=scanner.nextInt();

                switch (choice)
                {
                    case 1 -> register();
                    case 2 -> login();
                    case 3 -> exitApp();
                    default -> System.out.println("Invalid Choice.");
                }
            }
            else{
                showUserMenu();
            }
        }
    }

    public void register()
    {
        System.out.print("Enter username: ");
        String username=scanner.next();
        System.out.print("Enter password: ");
        String password=scanner.next();
        System.out.print("Enter Full Name:");
        scanner.nextLine();
        String fullName=scanner.nextLine();
        System.out.print("Enter contact: ");
        String contact = scanner.next();

        userService.registerUser(username,password,fullName,contact);
    }

    public void login()
    {
        System.out.print("Enter username: ");
        String username=scanner.next();
        System.out.print("Enter password: ");
        String password=scanner.next();
        userService.loginUser(username,password);
    }

    private void showUserMenu()
    {
        while (userService.isLoggedIn())
        {
            System.out.println("\n----- User Menu -----");
            System.out.println("1. Search Trains:");
            System.out.println("2. Book Ticket:");
            System.out.println("3. View My Tickets:");
            System.out.println("4. Cancel Tickets:");
            System.out.println("5. View All Trains:");
            System.out.println("6. Logout:");
            System.out.println("Enter Choice:");
            int choice=scanner.nextInt();
            switch (choice)
            {
                case 1 -> searchTrain();
                case 2 -> bookTicket();
                case 3 -> viewMyTicket();
                case 4 -> cancelTicket();
                case 5 -> bookingService.listAllTrains();
                case 6 -> userService.logOutUSer();
                default -> System.out.println("Invalid Choice.");
            }

        }
    }

    private void searchTrain()
    {
        System.out.println("Enter source station:");
        String source =scanner.next();
        System.out.println("Enter destination station:");
        String destination =scanner.next();

        List<Train> trains = bookingService.searchTrain(source,destination);
        if(trains.isEmpty())
        {
            System.out.println("No Trains Found between "+source + " and "+destination);
            return;
        }
        System.out.println("Trains Found:");
        for (Train train:trains)
        {
            System.out.println(train);
        }

        System.out.println("Do you want to book ticket ? (yes/no):");
        String choice =scanner.next();
        if(choice.equalsIgnoreCase("yes"))
        {
            System.out.println("Enter Train ID to book:");
            int trainID=scanner.nextInt();
            System.out.println("Enter number of seats to book:");
            int seats = scanner.nextInt();

            Ticket ticket = bookingService.bookTicket(userService.getCurrentUser(),trainID,seats);
            if(ticket!=null)
            {
                System.out.println("Booking successful!");
                System.out.println(ticket);
            }

        }
        else {
            System.out.println("Returning to user menu....");
        }
    }

    private void bookTicket()
    {
        System.out.println("Enter source station:");
        String source =scanner.next();
        System.out.println("Enter destination station:");
        String destination =scanner.next();
        List<Train> trains = bookingService.searchTrain(source,destination);
        if(trains.isEmpty())
        {
            System.out.println("No Trains available for booking.");
            return;
        }
        System.out.println("Available Trains:");
        for (Train train:trains)
        {
            System.out.println(train);
        }

        System.out.println("Enter Train ID to book:");
        int trainID=scanner.nextInt();
        System.out.println("Enter number of seats to book:");
        int seats = scanner.nextInt();

        Ticket ticket = bookingService.bookTicket(userService.getCurrentUser(),trainID,seats);
        if(ticket!=null)
        {
            System.out.println("Booking successful!");
            System.out.println(ticket);
        }
    }

    private void viewMyTicket()
    {
        List<Ticket> ticketByUser = bookingService.getTicketByUser(userService.getCurrentUser());
        if(ticketByUser.isEmpty())
        {
            System.out.println("No Ticket Booked yet");
        }
        else {
            System.out.println("Your Tickets:");
            for(Ticket ticket:ticketByUser)
            {
                System.out.println(ticket);
            }
        }
    }

    private void cancelTicket()
    {
        System.out.println("Enter Ticket ID to cancel:");
        int ticketID=scanner.nextInt();
        bookingService.cancelTicket(ticketID,userService.getCurrentUser());
    }


    private void exitApp()
    {
        System.out.println("Thank you for using IRTCT App.");
        System.exit(0);
    }
}