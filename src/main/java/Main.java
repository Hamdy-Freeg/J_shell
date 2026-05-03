import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        String[] builtin_commands = {"echo", "exit", "type"};

        
        while(true) {
            System.out.print("$ ");
            System.out.flush();
            
            String command = scanner.nextLine();

            String[] command_parts = command.split(" ", 2);
            String command_name = command_parts[0];

            if(command.equals("exit")) {
                break;
            }
            if(command_name.equals("echo")) {
                if (command_parts.length > 1) {
                    String echo_print = command_parts[1];
                    System.out.println(echo_print);
                } else {
                    System.out.println("");
                }
                continue;
            }
            if(command_name.equals("type")) {
                boolean is_exist = Arrays.asList(builtin_commands).contains(command_parts[1].trim());
                if(is_exist) {
                    System.out.println( command_parts[1].trim() + " is a shell builtin");
                } else {
                    System.out.println( command_parts[1] + ": not found");
                }
                continue;
            }



            System.out.println(command + ": command not found");
            

        }
        scanner.close();
        
    }
}
