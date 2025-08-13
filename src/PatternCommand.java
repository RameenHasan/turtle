public class PatternCommand implements Command{
    private String name;
    private String pattern;
    private int angle;

    public PatternCommand(String name, String pattern, int angle) {
        this.name = name;
        this.pattern = pattern;
        this.angle = angle;
    }
    @Override
    public void execute(Turtle turtle){
        for(char c : pattern.toCharArray()){
            switch (c){
                case 'F':
                    turtle.moveForward(50);
                    break;
                case '+':
                    turtle.turnRight(angle);
                    break;
                case '-':
                    turtle.turnLeft(angle);
                    break;
            }

        }
    }
    @Override
    public String getName(){
        return name;
    }
}