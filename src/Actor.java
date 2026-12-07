import java.awt.Color;
import java.awt.Graphics;
import java.awt.Polygon;
import java.util.List;
import java.util.function.Predicate;


abstract class Actor extends Thread {
  protected Cell loc;
  protected float redness;
  protected int initialTurns;
  protected int turns;
  protected int moves;
  protected int range;
  protected MoveStrategy strat;
  protected List<Polygon> display;
  protected Predicate<Cell> filter;
  protected ColorMixer color;

  // The trueRedness variable is necessary to hold the original team value since I need to offset the redness variable to change the rogue actors colour
  float trueRedness;
  Color colourTransition;

  // These are the 2 threadkill booleans for the red and blue actor threads
  boolean threadKill = false;
  boolean threadKill1 = false;
  
  //These are the timer related variables
  public Timer t = new Timer(4000);
  public Timer tP = new Timer(2000);

  public Actor(Cell inLoc, float inRedness, int inTurns, int inMoves, int inRange) {
    System.out.println(inLoc);
    setLocation(inLoc);
    redness = inRedness;
    trueRedness = redness;
    initialTurns = inTurns;
    turns = initialTurns;
    moves = inMoves;
    range = inRange;
    strat = new RandomMove();
    this.color = new ColorMixer();
    this.color.setHue((1.0f - redness) * ColorMixer.BLUE);
    this.color.setIntensity(1);
    this.colourTransition = color.mix(redness);
  }

  // This is the method which controls each actor thread in each of its states
  void startActor(Stage s) {
    if (!this.isTeamRed()) {
      Thread t1 = new Thread(()->{
        while (true) {
          // This transitions the CPU colour from green to blue in the 2 seconds
          if(this.t.remaining() > 2000){
            if(this instanceof Rogue){
              this.redness = 1 - ((float) t.remaining() / (t.jiffies/2));
              this.colourTransition = color.mixB(this.redness);
            }
            else{
              this.redness = (float) t.remaining() / (t.jiffies/2);
              this.colourTransition = color.mixB(this.redness);
            }
          }
          // In the remaining 2 seconds this contains what originally existed in the CPUMoving class to 'randomly' move each cpu
          // This does move each npc however many turns it has before resetting the timer and repeating
          if (this.t.remaining() < 2000){
            if(this instanceof Rogue){
              this.redness = 0;
              this.colourTransition = color.mixB(this.redness);
            }
            else{
              this.redness = 4;
              this.colourTransition = color.mixB(this.redness);
            }
            
            while(this.turnsLeft() > 0){
              System.out.println("Actor " + this + " moved an has " + this.turnsLeft() + " turns left");
              List<Cell> possibleLocs = s.getClearRadius(this.location(), this.getMoves(), true);
              possibleLocs.removeIf(this.filter);
              Cell nextLoc = this.strategy().chooseNextLoc(this.location(), possibleLocs);
              this.setLocation(nextLoc);
              this.turnTaken();
            }
          }
          if (this.t.completed() || this.turnsLeft() == 0){
            this.t = new Timer(4000);
            this.resetTurns();
            threadKill1 = true;
            System.out.println("Actor" + this + " got reset");
          }
        }
      });
      if(threadKill1){
        t1.interrupt();
        threadKill1 = false;
      }
      else{
        t1.start();
      }

    }
    else{
      // This is for the players actors and will only run when called from selecting target after turns are depleted
      Thread t2 = new Thread(()->{
        if(this.turnsLeft() == 0){
          this.tP = new Timer(2000);

          while(!this.tP.completed()){
            if(this instanceof Rogue){
              //System.out.println("its a rogue...");
              this.redness = ((float) tP.remaining() / (tP.jiffies/2));
              this.colourTransition = color.mixA(this.redness);
            }
            else{
              this.redness = (float) tP.remaining() / (tP.jiffies/2);
              this.colourTransition = color.mixA(this.redness);
            }
          }
          this.redness = 4;
          this.resetTurns();
          threadKill = true;
        }
      });
      
      if(threadKill){
        t2.interrupt();
      }
      else{
        t2.start();
      }     
    }
  }

  void paint(Graphics g) {
    for (Polygon p : display) {
      g.setColor(colourTransition);
      g.fillPolygon(p);
      g.setColor(Color.GRAY);
      g.drawPolygon(p);
    }
  }

  protected abstract void setPoly();

  boolean isTeamRed() {
    return trueRedness >= 0.5;
  }

  void setLocation(Cell inLoc) {
    loc = inLoc;
    setPoly();
  }

  void makeRedder(float amt) {
    redness = redness + amt;
    if (redness > 1.0f) {
      redness = 1.0f;
    }
  }

  public Cell location() {
    return loc;
  }

  public MoveStrategy strategy() {
    return strat;
  }

  public float getRedness() {
    return redness;
  }

  public int turnsLeft() {
    return turns;
  }

  public int maxTurns() {
    return initialTurns;
  }

  public void resetTurns() {
    turns = initialTurns;
  }

  public void turnTaken() {
    turns--;
  }

  public int getMoves() {
    return moves;
  }

  public int getRange() {
    return range;
  }

  public String toString() {
    return this.getClass().getName().toString();
  }
}
