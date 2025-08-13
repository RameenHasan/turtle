public class Pen {
    private boolean down = true;

    public void penUp(){
        down = false;
    }
    public void penDown(){
        down = true;
    }
    public boolean isDown() {
        return down;
    }
}