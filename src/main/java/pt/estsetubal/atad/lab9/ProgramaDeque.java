package pt.estsetubal.atad.lab9;

/**
 * Programa de demonstração do {@link Deque}.
 *
 * <p>Corre-o no fim do laboratório, quando {@code DequeCircularArrayTest} estiver
 * verde. Usa apenas o contrato {@link Deque}: a única linha que nomeia a
 * implementação é o {@code new DequeCircularArray<>()}.</p>
 *
 * <p><b>Saída esperada</b> (com a {@code DequeCircularArray} implementada):</p>
 *
 * <pre>
 * addLast("B")  -> [B]
 * addLast("C")  -> [B, C]
 * addFirst("A") -> [A, B, C]
 * peekFirst()  -> A | [A, B, C]
 * removeLast() -> C | [A, B]
 * clear()      -> []
 *
 * volta ao array -> [98, 99, 100, 101]
 * </pre>
 */
public class ProgramaDeque {

    public static void main(String[] args) {
        Deque<String> deque = new DequeCircularArray<>();

        deque.addLast("B");
        System.out.println("addLast(\"B\")  -> " + deque);
        deque.addLast("C");
        System.out.println("addLast(\"C\")  -> " + deque);
        deque.addFirst("A");
        System.out.println("addFirst(\"A\") -> " + deque);
        System.out.println("peekFirst()  -> " + deque.peekFirst() + " | " + deque);
        System.out.println("removeLast() -> " + deque.removeLast() + " | " + deque);
        deque.clear();
        System.out.println("clear()      -> " + deque);

        System.out.println();

        // Detalhe de implementação: a capacidade inicial da DequeCircularArray é 100.
        // Enche-se o array e removem-se 98 elementos para o front avançar;
        // os dois addLast seguintes escrevem no início do array ("dá a volta").
        // O contrato não expõe a capacidade — se a capacidade inicial mudar,
        // ajusta estes números.
        Deque<Integer> circular = new DequeCircularArray<>();
        for (int i = 0; i < 100; i++) {
            circular.addLast(i);
        }
        for (int i = 0; i < 98; i++) {
            circular.removeFirst();
        }
        circular.addLast(100);
        circular.addLast(101);
        System.out.println("volta ao array -> " + circular);
    }
}
