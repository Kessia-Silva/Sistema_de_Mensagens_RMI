import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        try {
            Registry registry = LocateRegistry.getRegistry("localhost");
            Menssagens stub = (Menssagens) registry.lookup("Menssagens");
            System.out.println("Escreva a menssagem a ser enviada");
            String menssagem = scanner.nextLine();
            stub.enviarMenssagem(menssagem);
            System.out.println("Menssagem enviada");
            stub.lerMenssagem();
            
        } catch (Exception e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }
    
}
