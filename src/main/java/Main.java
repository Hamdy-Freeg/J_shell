import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        
        while(true) {
            System.out.print("$ ");
            System.out.flush();

            string[] command_parts = command.split(" ", 2);
            String command_name = command_parts[0];

            String command = scanner.nextLine();
            if(command.equals("exit")) {
                break;
            }
            if(command_name.equals(echo)) {
                if (parts.length > 1) {
                    String echo_print = command_parts[1];
                    System.out.println(echo_print);
                } else {
                    System.out.println("");
                }
            }
            else {
                System.out.println(command + ": command not found");
            }

        }
        scanner.close();
        
    }
}
