package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class GreetingTest {

    @Test
    void testHelloBasic() {
        Greeting greeting = new Greeting();
        String result = greeting.hello("World");
        assertEquals("Hello, World!", result);
    }

    @Test
    void testHelloNull() {
        Greeting greeting = new Greeting();
        String result = greeting.hello(null);
        assertEquals("Hello, my friend.", result);
    }
}
