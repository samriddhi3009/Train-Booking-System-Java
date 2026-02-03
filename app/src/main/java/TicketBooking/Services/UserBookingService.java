package TicketBooking.Services;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.Scanner;
import java.util.stream.IntStream;

import com.fasterxml.jackson.core.*;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import TicketBooking.Entities.Ticket;
import TicketBooking.Entities.Train;
import TicketBooking.Entities.User;
import TicketBooking.Util.UserServiceUtil;

public class UserBookingService {
    private final static String USERS_PATH = "../LocalDB/User.json";

    static User user = new User();
    static Train train = new Train();

    private static  List<User> userList;  //List of users
    // ObjectMapper handles the conversion between JSON strings and Java objects
     static ObjectMapper obj = new ObjectMapper();

    // This code snippet is designed to manage user data by reading from a local
    // JSON file and converting that data into Java objects—a process known as
    // deserialization.
    public UserBookingService(User user) throws JsonParseException, JsonMappingException, IOException {   
        UserBookingService.user = user;
        LoadUserFromList();
        

    }
    public UserBookingService() throws JsonParseException, JsonMappingException, IOException{
        LoadUserFromList();
    }
    void LoadUserFromList()throws JsonParseException, JsonMappingException, IOException{
        File users = new File(USERS_PATH); // reads the User.json file - Source file
        userList = obj.readValue(users, new TypeReference<List<User>>() { // Method to deserialize JSON content from
                                                                          // given file and matches the keys in
                                                                          // the JSON (like "name" or "id") to the
                                                                          // fields in your User class, and creates
                                                                          // instances of those classes automatically.
        });
    }

    public  static Boolean SignUp(User user){
        try {
            userList.add(user);
            saveUserListToFile();
            return true;
            
        } catch (Exception e) {
            return false;
        }
        
    }

    public static boolean Login(){
       Optional<User> foundUser = userList.stream().filter(user1 -> {
            return user1.getName().equals(user.getName()) && UserServiceUtil.checkPassword(user.getPassword(), user1.getHasshedPassword());
        }).findFirst();
        return foundUser.isPresent();     //will return true if the user is present in the list
    }



     private static  void saveUserListToFile() throws IOException {
        File usersFile = new File(USERS_PATH);
        obj.writeValue(usersFile,userList); //the data in the userList is getting stored in the json file for maintaining records 
        
    }

    public  static void fetchBooking(){
        Optional<User> userBookingFetch=userList.stream().filter(user1->{
            return user1.getName().equals(user.getName()) && UserServiceUtil.checkPassword(user.getPassword(),user1.getHasshedPassword());
        }).findFirst();
        if (userBookingFetch.isPresent()) {
            userBookingFetch.get().printTickets();
            
        }
    }
    public  static List<Train> getTrain(String source , String destination){
        return TrainServices.SearchTrain(source, destination);

    }
    public static  List<List<Integer>> fetchSeat(){
        return train.getSeats();
    }

    public static  Boolean BookTrainSeat(Train train , int row , int seat){
        return null;
        
    }

    public static boolean CancelBooking(Ticket CancelTicket){

        Scanner sc = new Scanner(System.in);
        System.out.println("The ticket id is?");
        String TicketId=sc.nextLine();
        if (TicketId!=null) {
            
            //cancel tarin
         boolean removed=   user.getBookedtickets().removeIf(ticket->ticket.getTicketId().equalsIgnoreCase(CancelTicket.getTicketId()));
         return true;
        }
        
        else{
            System.out.println("Their is no valid Match.ThankYou");
            return false;
        }

    }
     public Boolean bookTrainSeat(Train train, int row, int seat) {
        try{
            TrainServices trainService = new TrainServices();
            List<List<Integer>> seats = train.getSeats();
            if (row >= 0 && row < seats.size() && seat >= 0 && seat < seats.get(row).size()) {
                if (seats.get(row).get(seat) == 0) {
                    seats.get(row).set(seat, 1);
                    train.setSeats(seats);
                    TrainServices.addTrain(train);
                    return true; // Booking successful
                } else {
                    return false; // Seat is already booked
                }
            } else {
                return false; // Invalid row or seat index
            }
        }catch (IOException ex){
            return Boolean.FALSE;
        }
    }
     public List<List<Integer>> fetchSeats(Train trainSelectedForBooking) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'fetchSeats'");
     }
}