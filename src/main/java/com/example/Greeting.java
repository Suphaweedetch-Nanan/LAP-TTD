package com.example;

public class Greeting {
    public String hello(String name) {
        if (name == null) {
            return "Hello, my friend.";
        }
        return "Hello, " + name + "!";
    }
}
