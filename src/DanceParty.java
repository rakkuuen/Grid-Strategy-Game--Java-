
import java.io.File;

public class DanceParty {
    PlayMusic danceParty;
    File call911 = new File("data/ambulance-siren.wav");

    DanceParty(Stage stage){
        System.out.println("911 are coming");
        danceParty = new PlayMusic(call911);
        ChoosingActor.called911 = true;
        stage.currentState = new ChoosingActor();

    }
    
}
