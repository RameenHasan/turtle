import javax.swing.*;
import java.awt.*;
public class Canvas extends JPanel{
    private Turtle turtle;

    public Canvas(Turtle turtle) {
        this.turtle = turtle;
        setPreferredSize(new Dimension(400,400));
        setBackground(Color.WHITE);
    }
    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        g.setColor(Color.BLACK);
        for (Line line : turtle.getLines()) {
            g.drawLine(line.getStart().getX(), line.getStart().getY(), line.getEnd().getX(), line.getEnd().getY());
        }
    }

}