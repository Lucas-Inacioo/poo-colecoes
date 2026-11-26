import java.util.*;

// Uma pessoa na fila, já pronta
class Customer {
    private final String name;
    private final boolean priority;

    public Customer(String name, boolean priority) {
        this.name = name;
        this.priority = priority;
    }

    public String getName() {
        return name;
    }

    public boolean isPriority() {
        return priority;
    }

    @Override
    public String toString() {
        return name;
    }
}

// Contrato da fila de atendimento, não altere esta interface
interface ServiceLine {
    boolean arrive(Customer customer);

    Customer serve();

    int waiting();

    String status();
}

// Escreva aqui a classe Cafeteria, que implementa ServiceLine

public class Solution02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());
        String[] commands = new String[n];

        for (int i = 0; i < n; i++) {
            commands[i] = scanner.nextLine();
        }
        scanner.close();

        ServiceLine line = new Cafeteria();
        int served = 0;

        // Processe os comandos aqui, na ordem da entrada, e conte em served quantas pessoas foram atendidas

        System.out.println("end: " + served + " served, " + line.waiting() + " waiting");
    }
}
