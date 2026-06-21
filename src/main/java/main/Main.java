package main;

import lara.framework.Framework;

public class Main {
    public static void main(String[] args) {
        Framework framework = new Framework();

        framework.inicializar("config.txt");

        framework.ejecutarMenu();
    }
}