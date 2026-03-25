package umg.edu.gt.listasenlazadas.retos;

import umg.edu.gt.listasenlazadas.simple.SinglyLinkedList;

/**
 * Laboratorio de retos para obligar a extender el codigo base de las estructuras.
 * Cada reto depende de un metodo nuevo que deve implementarse directamente
 en la clase de estructura correspondiente.
 */
 
public final class LinkedListChallenges {

    private LinkedListChallenges() {
    }

    public static void run() {
        System.out.println("=== RETOS DE IMPLEMENTACION ===");

        challenge1CountOccurrences();
        System.out.println();

        challenge2Clean();
        System.out.println();

        challenge3Reverse();
        System.out.println();

        challenge4RemoveDuplicates();
        System.out.println();
    }

    // 🔹 RETO 1 
    private static void challenge1CountOccurrences() {
        SinglyLinkedList<String> eventos = new SinglyLinkedList<>();
        eventos.addLast("LOGIN");
        eventos.addLast("CLICK");
        eventos.addLast("LOGIN");
        eventos.addLast("SCROLL");
        eventos.addLast("LOGIN");

        System.out.println("Reto 1 - Analitica de eventos");
        System.out.println("Eventos: " + eventos);

        int totalLogins = eventos.countOccurrences("LOGIN");

        System.out.println("Resultado esperado: 3");
        System.out.println("Resultado obtenido: " + totalLogins);
    }

    // 🔹 RETO 2
    private static void challenge2Clean() {
        SinglyLinkedList<Integer> lista = new SinglyLinkedList<>();
        lista.addLast(1);
        lista.addLast(2);
        lista.addLast(3);

        System.out.println("Reto 2 - Clean()");
        System.out.println("Antes: " + lista);

        int eliminados = lista.clean();

        System.out.println("Eliminados: " + eliminados);
        System.out.println("Después: " + lista);
    }

    // 🔹 RETO 3
    private static void challenge3Reverse() {
        SinglyLinkedList<Integer> lista = new SinglyLinkedList<>();
        lista.addLast(2);
        lista.addLast(4);
        lista.addLast(5);
        lista.addLast(6);

        System.out.println("Reto 3 - Reverse");
        System.out.println("Antes: " + lista);

        lista.reverseInPlace();

        System.out.println("Después: " + lista);
    }

    // 🔹 RETO 4
    private static void challenge4RemoveDuplicates() {
        SinglyLinkedList<String> lista = new SinglyLinkedList<>();
        lista.addLast("A");
        lista.addLast("B");
        lista.addLast("A");
        lista.addLast("C");
        lista.addLast("B");
        lista.addLast("D");

        System.out.println("Reto 4 - Remove Duplicates");
        System.out.println("Antes: " + lista);

        int eliminados = lista.removeDuplicates();

        System.out.println("Eliminados: " + eliminados);
        System.out.println("Después: " + lista);
    }
}