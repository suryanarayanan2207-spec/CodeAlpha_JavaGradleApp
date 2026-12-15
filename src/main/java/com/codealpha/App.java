package com.codealpha;

public class App {
    public String getGreeting() {
        return "Hello from Java & Gradle! CodeAlpha DevOps Internship - Task 3.";
    }

    public int addNumbers(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        App app = new App();
        System.out.println(app.getGreeting());
        System.out.println("Build verification check (2 + 3): " + app.addNumbers(2, 3));
    }
}