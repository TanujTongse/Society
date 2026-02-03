// SessionManager.java
package utility;

public class SessionManager {
    private static int currentUserId;
    private static String currentUsername;
    private static String currentUserName;
    private static String currentUserType;
    private static int currentSocietyId;
    
    public static void setCurrentUser(int userId, String username, String fullName, 
                                     String userType, int societyId) {
        currentUserId = userId;
        currentUsername = username;
        currentUserName = fullName;
        currentUserType = userType;
        currentSocietyId = societyId;
    }
    
    public static void clearSession() {
        currentUserId = 0;
        currentUsername = null;
        currentUserName = null;
        currentUserType = null;
        currentSocietyId = 0;
    }
    
    // Getters
    public static int getCurrentUserId() { return currentUserId; }
    public static String getCurrentUsername() { return currentUsername; }
    public static String getCurrentUserName() { return currentUserName; }
    public static String getCurrentUserType() { return currentUserType; }
    public static int getCurrentSocietyId() { return currentSocietyId; }
    
    public static boolean isLoggedIn() {
        return currentUserId != 0;
    }

    public static int getSocietyId() {
        return currentSocietyId;
    }

    public static int getUserId() {
        return currentUserId;
    }

   
    
   
}