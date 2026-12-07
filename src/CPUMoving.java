import java.awt.Graphics;

public class CPUMoving implements GameState {  
  @Override
  public void mouseClick(int x, int y, Stage s) {}

  @Override
  public void paint(Graphics g, Stage s, Actor a) {

    }     

  @Override
  public String toString() {
    return getClass().getSimpleName();
  }
}
