package TicketBooking.Util;

import org.mindrot.jbcrypt.BCrypt;

public class UserServiceUtil {
    public static String hasshedPassword(String simplePassword){
        return BCrypt.hashpw(simplePassword, BCrypt.gensalt());
    }
    public static boolean checkPassword(String plainPassword,String hasshedPassword){
        return BCrypt.checkpw(plainPassword, hasshedPassword);
    }
    
}
