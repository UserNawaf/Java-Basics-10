public class MovablePoint implements Movable {

    private int x;
    private  int y;
    private  xSpeed;
    private  int ySpeed;


    MovablePoint(int x, int y, int xSpeed, int ySpeed)
    {
        this.x = x;
        this.y = y;
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;

    }


    private int getX()
    {
        return x;
    }

    private void setX(int x)
    {
        this.x = x;
    }

    private int getY()
    {
        return y;
    }

    private void setY(int y)
    {
        this.y = y;
    }

    private void setxSpeed(int xSpeed)
    {
        this.xSpeed = xSpeed;
    }

    private int getxSpeed() {
        return xSpeed;
    }

    private void setySpeed(int ySpeed) {
        this.ySpeed = ySpeed;
    }

    private int getySpeed() {
        return ySpeed;
    }


    public void moveUp() {
        y += ySpeed;
    }

    public void moveDown() {

        y -= ySpeed;
    }

    public void moveLeft()
    {
        x -= xSpeed;

    }


    public void moveRight()
    {
        x += xSpeed;
    }


    @Override
    public String toString() {
        return "Point("+"x="+x+" "+ "y="+y+')';
    }
}

