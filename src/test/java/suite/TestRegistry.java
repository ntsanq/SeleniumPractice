package suite;

import enrich_exercises.*;

import java.util.List;

public class TestRegistry {

    public static List<Class<?>> getSmokeTests() {
        return List.of(
                ScrollTest.class
        );
    }

    public static List<Class<?>> getRegressionTests() {
        return List.of(
                HomePageTest.class
        );
    }

    public static List<Class<?>> getAllTests() {
        return List.of(
                AllProductsPageTest.class,
                CartPageTest.class,
                CheckOutPageTest.class,
                HomePageTest.class,
                LeftSideBarTest.class,
                PlaceOrderTest.class,
                ProductReviewTest.class,
                ScrollTest.class,
                TestCasePageTest.class,
                UserLoginTest.class,
                UserRegisterTest.class
        );
    }
}

