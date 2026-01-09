package api.endPoints;


public class Routes {

    public static String petStore_base_url = "https://petstore.swagger.io/v2";

    // user module url's
    public static String petStore_user_post_url = petStore_base_url + "/user";
    public static String petStore_user_get_url = petStore_base_url + "/user/{username}";
    public static String petStore_user_put_url = petStore_base_url + "/user/{username}";
    public static String petStore_user_delete_url = petStore_base_url + "/user/{username}";



}
