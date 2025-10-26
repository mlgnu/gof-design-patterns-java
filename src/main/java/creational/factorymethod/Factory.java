package creational.factorymethod;

public class Factory {
    public static void main(String[] args) {
        new HardEmulator().play();
        new MediumEmulator().play();
        new EasyEmulator().play();
    }
}

interface Game {
    void start();
}

class HardGame implements Game {
    @Override
    public void start() {
        System.out.println("starting hard game...");
    }
}


class MediumGame implements Game {
    @Override
    public void start() {
        System.out.println("starting medium game...");
    }
}

class EasyGame implements Game {
    @Override
    public void start() {
        System.out.println("starting easy game...");
    }
}

abstract class Emulator {
   abstract Game createGame();

   void play() {
       Game game = createGame();
       game.start();
   }

}

class HardEmulator extends Emulator {
    @Override
    public Game createGame() {
        return new HardGame();
    }
}

class MediumEmulator extends Emulator {
    @Override
    public Game createGame() {
        return new MediumGame();
    }
}

class EasyEmulator extends Emulator {
    @Override
    public Game createGame() {
        return new EasyGame();
    }
}
