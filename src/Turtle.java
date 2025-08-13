import java.util.ArrayList;

public class Turtle {
    private Point position;
    private double angle;
    private ArrayList<Line> lines;

    public Turtle(Point startPosition){
        this.position = startPosition;
        this.angle = 0;
        this.lines = new ArrayList<>();
    }

    public void moveForward(int distance){
        int newX = (int)(position.getX()+distance*Math.cos(Math.toRadians(angle)));
        int newY = (int)(position.getY()+distance*Math.sin(Math.toRadians(angle)));
        Point newPoint = new Point(newX,newY);
        lines.add(new Line(position,newPoint));
        position = newPoint;
    }
    public void turnRight(double degrees){
        angle += degrees;
    }
    public void turnLeft(double degrees){
        angle -= degrees;
    }

    public ArrayList<Line> getLines() {
        return lines;
    }
}