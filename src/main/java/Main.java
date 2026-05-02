import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        
        while(!command.equals("exit")) {
            System.out.print("$ ");
            String command = scanner.nextLine();

            System.out.println(command + ": command not found");
        }
        
    }
}
