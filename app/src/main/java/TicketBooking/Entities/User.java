package TicketBooking.Entities;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class User {
     @JsonProperty("name")
    private String name;
     @JsonProperty("password")
    private String password;
    @JsonProperty("hasshedpassword")
    private String hasshedpassword;
    @JsonProperty("Bookedtickets")
    private List<Ticket> Bookedtickets = new ArrayList<>();
     @JsonProperty("userId")
    private String userId;

    public User(String name , String password , String hasshedpassword  , List<Ticket> Bookedtickets,String userId ){
        this.name=name;
        this.Bookedtickets=Bookedtickets;
        this.password=password;
        this.hasshedpassword=hasshedpassword;
        this.userId=userId;
    }

    public User(){}

    public String getName(){
        return name;
    }

    public String getPassword(){
        return password;
    }
    public String getHasshedPassword(){
        return hasshedpassword;
    }
    public String getUserId(){
        return userId;
    }
    public List<Ticket> getBookedtickets(){
        return Bookedtickets;
    }

    public void printTickets(){
        for(int j =0 ; j<Bookedtickets.size() ;j++){
        Bookedtickets.get(j).TicketInfo();
    }
    }

     public void SetName(String name){
        this.name=name;
    }

    public void SetPassword(String password){
       this.password=password;
    }
    public void SetHasshedPassword(String hasshedpassword){
      this.hasshedpassword=hasshedpassword;
    }
   public  void SetUserId(String userId){
       this.userId=userId;
    }
    public void SetBookedtickets(List<Ticket>Bookedtickets){
       this.Bookedtickets=Bookedtickets;
    }
}
