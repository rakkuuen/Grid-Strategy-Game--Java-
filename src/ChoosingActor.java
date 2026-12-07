import java.awt.Graphics;
import java.util.Optional;
import java.io.File;

public class ChoosingActor implements GameState {
  static boolean called911 = false;
  boolean dance = false;
  DanceParty fun;
  PlayMusic danceParty;
  File call911 = new File("data/ambulance-siren.wav");
  @Override
  public void mouseClick(int x, int y, Stage s) {
    s.actorInAction = Optional.empty();
    for (Actor a : s.actors) {
      if (a.location().contains(x, y) && a.isTeamRed() && a.turnsLeft() > 0) {
        s.cellOverlay = s.grid.getRadius(a.location(), a.getMoves(), true);
        s.cellOverlay.removeIf(a.filter);
        s.actorInAction = Optional.of(a);
        s.currentState = new SelectingNewLocation();
        System.out.println("turns " + a.turns + " moves " + a.moves);
      }
    }
    if (s.actorInAction.isEmpty()) {
      if(called911 == false){
        s.menuOverlay.add(new MenuItem("Call 911", x, y + MenuItem.height,
        () -> fun = new DanceParty(s)));
      }
      else{
        s.menuOverlay.add(new MenuItem("911 r coming", x, y + MenuItem.height,
        () -> s.currentState = new ChoosingActor()));
      }
      s.menuOverlay.add(new MenuItem("woo", x, y,
        ()-> s.currentState = new SelectingMenuItem()));

      s.currentState = new SelectingMenuItem();
      s.menuOverlay.add(new MenuItem("Oops", x, y,
          () -> s.currentState = new ChoosingActor()));

      s.menuOverlay.add(new MenuItem("End Game", x, y + MenuItem.height * 2,
          () -> System.exit(0)));
    }
  }

  @Override
  public void paint(Graphics g, Stage s, Actor a) {}

  @Override
  public String toString() {
    return getClass().getSimpleName();
  }
}
