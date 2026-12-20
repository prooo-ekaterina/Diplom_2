package data;

import com.github.javafaker.Faker;

public class UserData {
    static Faker user = new Faker();
    public static final String NAME = user.name().firstName() + System.currentTimeMillis();
    public static final String EMAIL = user.internet().emailAddress() + System.currentTimeMillis();
    public static final String PASSWORD = user.regexify("[0-9]{8}");
    public static final String USER_PATH_CREATE = "api/auth/register";
    public static final String USER_PATH_LOGIN = "api/auth/login";
    public static final String USER_PATH_DELETE = "api/auth/user";
}
