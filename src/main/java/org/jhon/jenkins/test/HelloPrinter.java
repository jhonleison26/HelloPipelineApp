package org.jhon.jenkins.test;

import java.util.Random;

public class HelloPrinter {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: java HelloPrinter <name>");
            System.exit(1);
        }

        String name = args[0];
        Random rand = new Random();

        for (int i = 1; i <= 15; i++) {
            System.out.println("Hello I am " + name + " and I am printing the number " + i);
            try {
                // Espera entre 1 y 5 segundos
                int sleepTime = 1000 * (1 + rand.nextInt(5));
                Thread.sleep(sleepTime);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

