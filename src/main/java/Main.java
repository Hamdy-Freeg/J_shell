import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        
        while(true) {
            System.out.print("$ ");
            System.out.flush();

            String command = scanner.nextLine();
            if(command.equals("exit")) {
                break;
            }
            if(command.startsWith("echo ")) {
                String echo_print = command.substring(5);
                System.out.println(echo_print);
                continue;
            }

            System.out.println(command + ": command not found");
        }
        scanner.close();
        
    }
}
