import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HelloworldTest {

    @Test
    public void testGetMessage() {

        Helloworld app = new Helloworld();

        String actualMessage = app.getMessage();

        String expectedMessage = "Hello world from Maven and Jenkins pipeline build------!";

        assertEquals(expectedMessage, actualMessage);
    }
}