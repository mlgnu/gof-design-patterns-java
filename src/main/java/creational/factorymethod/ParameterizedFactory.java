package creational.factorymethod;

public class ParameterizedFactory {
        public static void main(String[] args) {
            new ParameterizedEmulator(GameDifficulty.EASY).play();
            new ParameterizedEmulator(GameDifficulty.MEDIUM).play();
            new ParameterizedEmulator(GameDifficulty.HARD).play();
        }
    }

    enum GameDifficulty {
        EASY, MEDIUM, HARD
    }

     class ParameterizedEmulator extends Emulator {
        private final GameDifficulty difficulty;

        public ParameterizedEmulator(GameDifficulty difficulty) {
            this.difficulty = difficulty;
        }

        @Override
        public Game createGame() {
            return switch (difficulty) {
                case EASY -> new EasyGame();
                case MEDIUM -> new MediumGame();
                case HARD -> new HardGame();
            };
        }
    }

