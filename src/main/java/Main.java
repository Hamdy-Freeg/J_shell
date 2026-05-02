import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        
        while(true) {
            System.out.print("$ ");
            String user_input = scanner.nextLine();

            System.out.println(user_input + ": command not found");
        }
        
    }
}
