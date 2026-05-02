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
                int idx_of_starting = command.indexOf("echo");
                if (idx_of_starting != -1) {
                    String echo_print = command.substring(idx_of_starting); 
                    System.out.println(echo_print.trim());
                }
                continue;
            }

            System.out.println(command + ": command not found");
        }
        scanner.close();
        
    }
}
