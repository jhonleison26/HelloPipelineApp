package org.jhon.jenkins.test;

import java.util.Random;

public class HelloPrinter {

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Debe enviar un nombre como parámetro.");
            return;
        }

        String name = args[0];
        Random random = new Random();

        for (int i = 1; i <= 15; i++) {
            System.out.println("Hello I am " + name + " and I am printing the number " + i);

            // Espera aleatoria entre 1 y 5 segundos
            try {
                int waitTime = 1000 * (1 + random.nextInt(5));
                Thread.sleep(waitTime);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}


