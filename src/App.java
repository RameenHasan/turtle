import javax.swing.*;
import java.util.*;
import javax.swing.JFrame;

public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create turtle starting at middle
        Turtle turtle = new Turtle(new Point(200, 200));

        // Available patterns
        Command[] commands = {
                new squareCommand(),
                new ZigZagCommand()
        };

        // Menu
        System.out.println("Choose pattern to draw:");
        for (int i = 0; i < commands.length; i++) {
            System.out.println((i + 1) + ". " + commands[i].getName());
        }

        int choice = sc.nextInt();
        if (choice >= 1 && choice <= commands.length) {
            commands[choice - 1].execute(turtle);
        } else {
            System.out.println("Invalid choice");
            return;
        }

        // Display in JFrame
        JFrame frame = new JFrame("Pattern Drawing");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new Canvas(turtle));
        frame.pack();
        frame.setVisible(true);
    }
}