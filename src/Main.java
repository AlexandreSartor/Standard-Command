// Command
interface Command {
    void execute();
}

// Receiver (quem faz o trabalho real)
class MusicPlayer {
    void play() {
        System.out.println("Tocando música");
    }

    void pause() {
        System.out.println("Música pausada");
    }
}

// Concrete Commands
class PlayCommand implements Command {
    private MusicPlayer player;

    public PlayCommand(MusicPlayer player) {
        this.player = player;
    }

    public void execute() {
        player.play();
    }
}

class PauseCommand implements Command {
    private MusicPlayer player;

    public PauseCommand(MusicPlayer player) {
        this.player = player;
    }

    public void execute() {
        player.pause();
    }
}

// Invoker (botão)
class Button {
    private Command command;

    public Button(Command command) {
        this.command = command;
    }

    public void click() {
        command.execute();
    }
}


public class Main {
    public static void main(String[] args) {
        MusicPlayer player = new MusicPlayer();

        Command play = new PlayCommand(player);
        Command pause = new PauseCommand(player);

        Button playButton = new Button(play);
        Button pauseButton = new Button(pause);

        playButton.click();  // Tocando música
        pauseButton.click(); // Música pausada
    }
}