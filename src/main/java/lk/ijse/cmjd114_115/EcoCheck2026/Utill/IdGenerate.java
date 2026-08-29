package lk.ijse.cmjd114_115.EcoCheck2026.Utill;

import java.util.UUID;

public class IdGenerate {

    public static String climateActionId(){
        // Extracts the first 8 alphanumeric characters of the UUID
        return "CA-" + UUID.randomUUID().toString().substring(0, 8);
    }

    public static String actionCategoryId(){
        return "AC-" + UUID.randomUUID().toString().substring(0, 8);
    }

    public static String goalId(){
        return "GL-" + UUID.randomUUID().toString().substring(0, 8);
    }

    public static String userActionId(){
        return "UA-" + UUID.randomUUID().toString().substring(0, 8);
    }

    public static String userId(){
        return "US-" + UUID.randomUUID().toString().substring(0, 8);
    }
}
