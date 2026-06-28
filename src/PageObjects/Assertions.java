package PageObjects;

import org.testng.Assert;

public class Assertions extends Actions {

    public void assertOrderConfirmationMessage() {

        String actualMessage = getOrderConfirmationMessage();

        System.out.println(actualMessage);

        Assert.assertEquals(
                actualMessage,
                "Congratulations! Your order has been confirmed!",
                "Order confirmation message is not correct"
        );
    }
}