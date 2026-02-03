package TicketBooking.Services;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import TicketBooking.Entities.Train;

public class TrainServices {

    static Train train = new Train();
    private static final String Train_DB ="../LocalDB/Train.json";
   private static List<Train> train_list = new ArrayList<>();
   
    static ObjectMapper obj = new ObjectMapper();

   public TrainServices() throws JsonParseException, JsonMappingException, IOException{
    File train = new File(Train_DB);
    train_list = obj.readValue(train, new TypeReference<List<Train>>(){});
        
    } 

    public static List<Train> SearchTrain(String source , String destination){
        return train_list.stream().filter(train1->
            {
                return IsValid(train , source ,  destination );
            }
        ).collect(Collectors.toList());
        }

    private static boolean IsValid(Train train2, String source, String destination) {
        List<String> stations = train.getStations();
        int sourceIndex = stations.indexOf(source.toLowerCase());
        int destinationIndex = stations.indexOf(destination.toLowerCase());

        return (sourceIndex!=0 && destinationIndex!=0 && sourceIndex-destinationIndex>0);
        
        
       
    }
    public static void addTrain(Train newTrain) throws JsonGenerationException, JsonMappingException, IOException{
        Optional<Train> NewTrainToAdd=train_list.stream().filter(train->{
            return newTrain.getTrainId().equalsIgnoreCase(train.getTrainId());
        }).findAny();

        if(NewTrainToAdd.isPresent()){
            UpdateTrain(newTrain);
            return;
        }
        train_list.add(newTrain);
        addToTrainfile();
    }

    private static void addToTrainfile() throws JsonGenerationException, JsonMappingException, IOException {
      File file = new File(Train_DB);
      obj.writeValue(file, train_list);
    }

    private static void UpdateTrain(Train UpdatedTrain) throws JsonGenerationException, JsonMappingException, IOException {
       OptionalInt index = IntStream.range(0,train_list.size()).filter(i->{
        return train_list.get(i).getTrainId().equalsIgnoreCase(UpdatedTrain.getTrainId());
       }).findFirst();

       if (index.isPresent()) {
        train_list.set(index.getAsInt(), UpdatedTrain);
        addToTrainfile();
        
       }
       else{
        addTrain(UpdatedTrain);
       }
    }

    
    }
        
     
   

