package com.example;

import com.google.gson.Gson; // Import Gson

public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");

        // Use Gson to serialize an object
        Gson gson = new Gson();
        MyObject obj = new MyObject("Maven", 4);
        String json = gson.toJson(obj);
        System.out.println("Object as JSON: " + json);
    }
}

class MyObject {
    String name;
    int value;

    public MyObject(String name, int value) {
        this.name = name;
        this.value = value;
    }
}