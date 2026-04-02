package greeter;

import greeter.Greeter;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GreeterTest {
    private Strategy strategy;

    @Test
    public void testSaysHello() {
        Greeter greeter = new Greeter(strategy);
        assertEquals("Hello.", greeter.greet());
    }

    @Test
    public void testSaysHelloFormally() {
        Greeter greeter = new Greeter(strategy);
        //greeter.setFormality("formal");
        assertEquals("Good evening, sir.", greeter.greet());
    }

    @Test
    public void testSaysHelloCasually() {
        Greeter greeter = new Greeter(strategy);
        //greeter.setFormality("casual");
        assertEquals("Sup bro?", greeter.greet());
    }

    @Test
    public void testSaysHelloIntimately() {
        Greeter greeter = new Greeter(strategy);
        //greeter.setFormality("intimate");
        assertEquals("Hello Darling!", greeter.greet());
    }
}
