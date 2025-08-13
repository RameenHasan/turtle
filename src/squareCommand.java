public class squareCommand implements Command{
    @Override
    public void execute(Turtle turtle) {
        String pattern = "F+F+F+F";
        int angle = 90;

        for (char c : pattern.toCharArray()) {
            switch (c) {
                case 'F': turtle.moveForward(50); break;
                case '+': turtle.turnRight(angle); break;
                case '-': turtle.turnLeft(angle); break;
            }
        }
    }
    @Override
    public String getName(){
        return "square";
    }
}