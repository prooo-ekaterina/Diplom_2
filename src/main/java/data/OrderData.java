package data;

import com.github.javafaker.Faker;

public class OrderData {
    public static final Faker faker = new Faker();
    public static final String ORDER_PATH = "api/orders";
    public static final String GET_ORDERS_PATH = "api/orders/all";
    public static final String GET_INGREDIENTS_PATH = "/api/ingredients";
    public static final String INVALID_HASH_ONE = faker.regexify("[a-z0-9]{8}");
    public static final String INVALID_HASH_TWO = faker.regexify("[a-z0-9]{8}");
}
