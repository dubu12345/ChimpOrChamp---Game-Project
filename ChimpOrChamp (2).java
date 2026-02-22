import javax.sound.sampled.*;
import java.io.File;
import java.util.Random;
import java.util.Scanner;
import java.io.IOException;

public class ChimpOrChamp {
    private static Clip clip;
    //COLORS
    static final String ANSI_RESET = "\u001B[0m";
    static final String ANSI_BLUE = "\u001B[34m";
    static final String BLUE_BOLD = "\033[1;34m";
    static final String LIGHTBLUE = "\u001B[94m";
    static final String ANSI_GREEN = "\u001B[32m";
    static final String ANSI_MAGENTA = "\u001B[35m";
    static final String ANSI_YELLOW = "\u001B[33m";
    static final String ANSI_RED = "\u001B[31m";
    static final String RED_BOLD = "\033[1;31m";
    static final String CYAN_BOLD = "\033[1;36m";
    static final String ANSI_CYAN = "\033[0;36m";
    static final String ANSI_WHITE = "\u001B[37m";
    static final String ANSI_BLACK = "\u001B[30m";
    static final String BLACK_BOLD = "\u001B[1;30m";
    static final String WHITE_BG = "\u001B[47m";
    static final String BLACK_BG = "\u001B[40m";
    static final String RED_BG = "\u001B[41m";
    static final String MAGENTA_BG = "\u001B[45m";

    // COINTOSS CONSTANT
    public static final int HEADS = 1;
    public static final int TAILS = 2;

    // COINTOSS VAR
    public static boolean userWon = false;
    public static int winnerIndex = 0;

    private static void clearConsole() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private static void clearScreen() {
        try {
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        } catch (Exception e) {
            System.out.println("Failed to clear screen.");
        }
    }

    public static void loadingAudio(String filePath) {
        new Thread(() -> {
            try {
                File soundFile = new File(filePath);
                AudioInputStream audioIn = AudioSystem.getAudioInputStream(soundFile);
                Clip clip = AudioSystem.getClip();
                clip.open(audioIn);
                clip.start();

                Thread.sleep(clip.getMicrosecondLength() / 1000);
                clip.close();
                audioIn.close();

            } catch (Exception e) {
                System.out.println("Error playing sound: " + e.getMessage());
            }
        }).start();
    }

    public static void coinToss () throws InterruptedException {

        String head =
                ANSI_YELLOW + "             %%%%%%%%%%%%       \n" +
                        "          %%%%          %%%%   \n" +
                        "         %%%    .-'~\"-.   %%% \n" +
                        "       %%%     / `-    \\    %%% \n" +
                        "      %%      />  `.  -.|     %% \n" +
                        "      %%     /_     '-.__)    %% \n" +
                        "      %%     |-  _.' \\ |      %% \n" +
                        "      %%     `~~;     \\\\      %% \n" +
                        "       %%%    /      \\\\)    %%% \n" +
                        "         %%%  '.___.-'`    %%% \n" +
                        "          %%%%          %%%% \n" +
                        "             %%%%%%%%%%%%       " + ANSI_RESET;

        String tail =
                ANSI_YELLOW + "		 %%%%%%%%%%%% \n" +
                        "	      %%%%          %%%% \n" +
                        "	    %%%    .~~-.      %%% \n" +
                        "	  %%%     /  ,__`)      %%% \n" +
                        "	 %%      |    \\o/|'-.     %% \n" +
                        "	 %%      |       /  ,\\    %% \n" +
                        "	 %%	 |      ('--./    %% \n" +
                        "	 %%	 /       \\        %% \n" +
                        "	  %%%	/  ,  , , \\     %%% \n" +
                        "	    %%% `-'--'--'-'   %%% \n" +
                        "             %%%%           %%%% \n" +
                        "	        %%%%%%%%%%%% " + ANSI_RESET;

        String[] frames =  {

                ANSI_YELLOW + "             %%%%%%%%%%%%       \n" +
                        "          %%%%          %%%%   \n" +
                        "         %%%    .-'~\"-.   %%% \n" +
                        "       %%%     / `-    \\    %%% \n" +
                        "      %%      />  `.  -.|     %% \n" +
                        "      %%     /_     '-.__)    %% \n" +
                        "      %%     |-  _.' \\ |      %% \n" +
                        "      %%     `~~;     \\\\      %% \n" +
                        "       %%%    /      \\\\)    %%% \n" +
                        "         %%%  '.___.-'`    %%% \n" +
                        "          %%%%          %%%% \n" +
                        "             %%%%%%%%%%%%       ",

                "		 %%%%%%%%%% \n" +
                        "	       %%          %% \n" +
                        "	     %%     -'~\"-.   %% \n" +
                        "	    %%      `-    \\   %% \n" +
                        "	   %%     >  `.  -.|   %% \n" +
                        "	   %%          '-.__   %% \n" +
                        "	   %%	 |-  _.'       %% \n" +
                        "	   %%	 `~~;     \\    %% \n" +
                        "	    %%	 /      \\     %% \n" +
                        "	     %%  '._  . '    %% \n" +
                        "               %%          %% \n" +
                        "		 %%%%%%%%%% ",

                "		   %%%%%% \n" +
                        "	         %%      %% \n" +
                        "	       %%  .-'   . %% \n" +
                        "	     %%              %% \n" +
                        "	   %%        `    .    %% \n" +
                        "	   %%          '-._    %% \n" +
                        "	   %%	  -   .' \\     %% \n" +
                        "	   %%	 `~ ;          %% \n" +
                        "	     %%	          )  %% \n" +
                        "	       %%   .___.- %% \n" +
                        "                 %%      %% \n" +
                        "		   %%%%%% ",

                "	 	     %% \n" +
                        "		    %% \n" +
                        "		   %% \n" +
                        "	          %% \n" +
                        "                %% \n" +
                        "	        %% \n" +
                        "                %% \n" +
                        "                 %% \n" +
                        "                  %% \n" +
                        "                   %% \n" +
                        "                    %% \n" +
                        "                     %% ",

                "		   %%%%%% \n" +
                        "	         %%      %% \n" +
                        "	       %%   .~~-.  %% \n" +
                        "	     %%     ,__`     %% \n" +
                        "	   %%             '-   %% \n" +
                        "	   %%    |          -. %% \n" +
                        "	   %%    |      ('-    %% \n" +
                        "	   %%	               %% \n" +
                        "	     %%	         , \\ %% \n" +
                        "	       %%  `-' -'- %% \n" +
                        "                 %%      %% \n" +
                        "		   %%%%%% ",

                "		 %%%%%%%%%%%% \n" +
                        "	       %%%          %%% \n" +
                        "	     %%%     .~~-.    %%% \n" +
                        "	    %%         ,__`)    %% \n" +
                        "	   %%            \\o '-. %% \n" +
                        "	   %%      |       /     %% \n" +
                        "	   %%	   |      ('--.  %% \n" +
                        "	   %%	                 %% \n" +
                        "	    %%	  /  ,  , , \\    %% \n" +
                        "	     %%%  `-' -'-- -'  %%% \n" +
                        "                %%%         %%% \n" +
                        "		 %%%%%%%%%%%% ",

                "		 %%%%%%%%%%%% \n" +
                        "	      %%%%          %%%% \n" +
                        "	    %%%    .~~-.      %%% \n" +
                        "	  %%%     /  ,__`)      %%% \n" +
                        "	 %%      |    \\o/|'-.     %% \n" +
                        "	 %%      |       /  ,\\    %% \n" +
                        "	 %%	 |      ('--./    %% \n" +
                        "	 %%	 /       \\        %% \n" +
                        "	  %%%	/  ,  , , \\     %%% \n" +
                        "	    %%% `-'--'--'-'   %%% \n" +
                        "             %%%%           %%%% \n" +
                        "	        %%%%%%%%%%%% ",

                "	 	     %% \n" +
                        "		    %% \n" +
                        "		   %% \n" +
                        "	          %% \n" +
                        "                %% \n" +
                        "	        %% \n" +
                        "                %% \n" +
                        "                 %% \n" +
                        "                  %% \n" +
                        "                   %% \n" +
                        "                    %% \n" +
                        "                     %% ",

                "		   %%%%%% \n" +
                        "	         %%      %% \n" +
                        "	       %%  .-'   . %% \n" +
                        "	     %%              %% \n" +
                        "	   %%        `    .    %% \n" +
                        "	   %%          '-._    %% \n" +
                        "	   %%	  -   .' \\     %% \n" +
                        "	   %%	 `~ ;          %% \n" +
                        "	     %%	          )  %% \n" +
                        "	       %%   .___.- %% \n" +
                        "                 %%      %% \n" +
                        "		   %%%%%% ",

                "		 %%%%%%%%%% \n" +
                        "	       %%          %% \n" +
                        "	     %%     -'~\"-.   %% \n" +
                        "	    %%      `-    \\   %% \n" +
                        "	   %%     >  `.  -.|   %% \n" +
                        "	   %%          '-.__   %% \n" +
                        "	   %%	 |-  _.'       %% \n" +
                        "	   %%	 `~~;     \\    %% \n" +
                        "	    %%	 /      \\     %% \n" +
                        "	     %%  '._  . '    %% \n" +
                        "               %%          %% \n" +
                        "		 %%%%%%%%%% " + ANSI_RESET
        };

        Random random = new Random();
        int totalFrames = random.nextInt(15) + 40;
        for (int i = 0; i < totalFrames; i++) {
            clearConsole();
            System.out.println(frames[i % frames.length]);
            Thread.sleep(50);
        }
        clearScreen();
    }

    private static void win() {
        String win =
                ANSI_GREEN + "\n" +
                        "\n" +
                        "\n" +
                        "\n" +
                        "\n" +
                        "                                   ┌──────────────────────────────────────────────────────────────────────────────────────────────┐ \n" +
                        "\n" +
                        "                                           	   _  _   ___   __ __     ___  ____   ____    ______ __  __  ____  \n" +
                        "                                            	   \\\\//  // \\\\  || ||    // \\\\ || \\\\ ||       | || | ||  || ||     \n" +
                        "                                             	    )/  ((   )) || ||    ||=|| ||_// ||==       ||   ||==|| ||==   \n" +
                        "                                           	   //    \\\\_//  \\\\_//    || || || \\\\ ||___      ||   ||  || ||___   \n" +
                        "\n" +
                        ANSI_MAGENTA + "							        ___ __  __  ___  ___  ___ ____  __ \n" +
                        "    							       //   ||  || // \\\\ ||\\\\//|| || \\\\ || \n" +
                        " 							      ((    ||==|| ||=|| || \\/ || ||_// || \n" +
                        " 							       \\\\__ ||  || || || ||    || ||    .. \n" + ANSI_RESET +
                        "\n" +
                        "\n" +
                        "\n" +
                        ANSI_YELLOW + "								              .-\"-. \n" +
                        "								             /_-.-_\\_ \n" +
                        "								           /|( o o )|\\ \n" +
                        "							                  | //  \"  \\ | \\   \n" +
                        "								         / / \\'---'/ \\ \\ \n" +
                        "								         \\ \\_/`\"\"\"`\\_/ / \n" +
                        "								          \\           / \n" + ANSI_RESET +
                        ANSI_GREEN + "                                                                CONGRATULATIONS! YOU WON THE GAME \n" +
                        "\n" +
                        "\n" +
                        "                                   └─────────────────────────────────────────────────────────────────────────────────────────────┘\n" +
                        "\n" +
                        "\n" +
                        "\n" +
                        "\n" +
                        "\n" + ANSI_RESET;
        loadingAudio("C:\\Program Files\\Java\\jdk-23\\bin\\win.wav");
        System.out.println(win);
    }

    private static void lose() {
        String lose =
                ANSI_RED + "\n" +
                        "\n" +
                        "\n" +
                        "\n" +
                        "\n" +
                        "                                   ┌──────────────────────────────────────────────────────────────────────────────────────────────┐ \n" +
                        "\n" +
                        "                                           	    _  _   ___   __ __     ___  ____   ____    ______ __  __  ____  \n" +
                        "                                            	    \\\\//  // \\\\  || ||    // \\\\ || \\\\ ||       | || | ||  || ||     \n" +
                        "                                             	     )/  ((   )) || ||    ||=|| ||_// ||==       ||   ||==|| ||==   \n" +
                        "                                           	    //    \\\\_//  \\\\_//    || || || \\\\ ||___      ||   ||  || ||___   \n" +
                        "\n" +
                        ANSI_MAGENTA + "							           ___ __  __ __ ___  ___ ____  __ \n" +
                        "							          //   ||  || || ||\\\\//|| || \\\\ || \n" +
                        "							         ((    ||==|| || || \\/ || ||_// || \n" +
                        "							          \\\\__ ||  || || ||    || ||    .. \n" + ANSI_RESET +
                        "\n" +
                        "\n" +
                        ANSI_YELLOW + "									        .-\"-. \n" +
                        "									      _/.-.-.\\_ \n" +
                        "									     ( ( o o ) ) \n" +
                        "									      |/  \"  \\|     \n" +
                        "									       \\ .-. / \n" +
                        "									       /`\"\"\"`\\ \n" +
                        "									      /       \\ \n" + ANSI_RESET +
                        ANSI_RED + "                                                                          YOU LOST THE GAME \n" +
                        "\n" +
                        "\n" +
                        "                                   └─────────────────────────────────────────────────────────────────────────────────────────────┘\n" +
                        "\n" +
                        "\n" +
                        "\n" +
                        "\n" +
                        "\n" + ANSI_RESET;
        loadingAudio("C:\\Program Files\\Java\\jdk-23\\bin\\lose.wav");
        System.out.println(lose);
    }

    private static void gameSettings(Scanner scanner) throws IOException {
        String settings =
                ANSI_GREEN + "\n" +
                        "\n" +
                        "                                    ┌──────────────────────────────────────────────────────────────────────────────────────────────┐ \n" +
                        "                                    ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░   \n" +
                        "                                    ░░░░░░░░░░░░░░░░░░░░░░░░█▀▀░█▀█░█▄█░█▀▀░░░█▀▀░█▀▀░▀█▀░▀█▀░▀█▀░█▀█░█▀▀░█▀▀░░░░░░░░░░░░░░░░░░░░░░░ \n" +
                        "                                    ░░░░░░░░░░░░░░░░░░░░░░░░█░█░█▀█░█░█░█▀▀░░░▀▀█░█▀▀░░█░░░█░░░█░░█░█░█░█░▀▀█░░░░░░░░░░░░░░░░░░░░░░░ \n" +
                        "                                    ░░░░░░░░░░░░░░░░░░░░░░░░▀▀▀░▀░▀░▀░▀░▀▀▀░░░▀▀▀░▀▀▀░░▀░░░▀░░▀▀▀░▀░▀░▀▀▀░▀▀▀░░░░░░░░░░░░░░░░░░░░░░░ \n" +
                        "                                    ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░   \n" +
                        "\n" +
                        "\n" +
                        "                                                   AUDIO SETTINGS:  \n" +
                        "                                                   Press 1 to turn on Game Audio    * +++++++++++++++++++++++++++++++ *  \n" +
                        "                                                   Press 2 to mute Game Audio       * ------------------------------- *   \n" +
                        "\n" +
                        "\n" +
                        "\n" +
                        "\n" +
                        "                                                          ─────── Press 'M' to go back to Game Menu ─────── \n" +
                        "                                    └─────────────────────────────────────────────────────────────────────────────────────────────┘" + ANSI_RESET;

        String error =
                ANSI_RED + "\n" +
                        "                                                         ┌────────────────────────────────────────────────┐ \n" +
                        "\n" +
                        "                                                                 Unknown input. Please try again. \n" +
                        "\n" +
                        "                                                         └────────────────────────────────────────────────┘" + ANSI_RESET;

        while (true) {
            clearScreen();
            System.out.println(settings);
            String audio = scanner.nextLine().trim();

            switch (audio.toUpperCase()) {
                case "1":
                    startBackgroundMusic("C:\\Program Files\\Java\\jdk-23\\bin\\bgaudio.WAV");
                    break;
                case "2":
                    stopMusic();
                    break;
                case "M":
                    try {
                        main(new String[]{});
                    } catch (IOException e) {
                        e.printStackTrace();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    break;
                default:
                    System.out.println(error);
                    audio = scanner.nextLine();
            }
        }
    }

    public static void startBackgroundMusic(String filePath) {
        Scanner scanner = new Scanner(System.in);

        String gameAudio1 = ANSI_RED +
                "          ┌────────────────────────────────────────────────┐ \n" +
                "          │                                                │ \n" +
                "          │            Game audio is playing...            │ \n" +
                "          │                                                │ \n" +
                "          └────────────────────────────────────────────────┘" + ANSI_RESET;

        String invalid = ANSI_RED +
                "          ┌────────────────────────────────────────────────┐ \n" +
                "          │                                                │     \n" +
                "          │                 Invalid Input                  │     \n" +
                "          │        Press '2' to turn off Game Audio        │     \n" +
                "          │          Press 'M' to go back to menu          │     \n" +
                "          │                                                │     \n" +
                "          └────────────────────────────────────────────────┘" + ANSI_RESET;

        System.out.println(gameAudio1);
        if (clip != null && clip.isRunning()) {
            System.out.println(gameAudio1);
            return;
        }

        Thread musicThread = new Thread(() -> playSound(filePath));
        musicThread.start();

        String key2 = scanner.nextLine();
        while (true) {
            switch (key2.toUpperCase()) {
                case "2":
                    stopMusic();
                case "M":
                    try {
                        main(new String[]{});
                    } catch (IOException e) {
                        e.printStackTrace();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    return;
                default:
                    System.out.println(invalid);
                    key2 = scanner.nextLine();
            }
        }
    }

    public static void playSound(String filePath) {
        try {
            File soundFile = new File(filePath);

            if (!soundFile.exists()) {
                System.out.println("File not found: " + soundFile.getAbsolutePath());
                return;
            }

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);
            clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.loop(Clip.LOOP_CONTINUOUSLY);
            clip.start();

        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    public static void stopMusic() {
        Scanner scanner = new Scanner(System.in);

        String gameAudio0 = ANSI_RED +
                "          ┌────────────────────────────────────────────────┐ \n" +
                "          │                                                │ \n" +
                "          │         Game audio stopped playing...          │ \n" +
                "          │                                                │ \n" +
                "          └────────────────────────────────────────────────┘" + ANSI_RESET;

        String noMusic = ANSI_RED +
                "          ┌────────────────────────────────────────────────┐ \n" +
                "          │                                                │ \n" +
                "          │            No music is playing...              │ \n" +
                "          │                                                │ \n" +
                "          └────────────────────────────────────────────────┘" + ANSI_RESET;

        String invalid = ANSI_RED +
                "          ┌────────────────────────────────────────────────┐ \n" +
                "          │                                                │     \n" +
                "          │         Press '1' to turn on Game Audio        │     \n" +
                "          │          Press 'M' to go back to menu          │     \n" +
                "          │                                                │     \n" +
                "          └────────────────────────────────────────────────┘" + ANSI_RESET;

        if (clip != null && clip.isRunning()) {
            clip.stop();
            clip.close();
            clip = null;
            System.out.println(gameAudio0);
        } else {
            System.out.println(noMusic);
        }

        String key3 = "";
        while (true) {
            switch (key3.toUpperCase()) {
                case "1":
                    startBackgroundMusic("C:\\Program Files\\Java\\jdk-23\\bin\\gameaudio.WAV");
                case "M":
                    try {
                        main(new String[]{});
                    } catch (IOException e) {
                        e.printStackTrace();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    return;
                default:
                    System.out.println(invalid);
                    key3 = scanner.nextLine();
            }
        }
    }

    private static void gameInstructions() throws IOException, InterruptedException {
        String instructions =
                ANSI_BLUE + "\n" +
                        "\n" +
                        "                                  ┌──────────────────────────────────────────────────────────────────────────────────────────────┐ \n" +
                        "\n" +
                        "                                                                           WELCOME TO \n" +
                        "                                        ____   ___  __ ____   ____  ____   ___ ______    ___  ___  ___  ______   ___ __  __ \n" +
                        "                                        || \\\\ // \\\\ || || \\\\ ||    ||     //   | || |    ||\\\\//|| // \\\\ | || |  //   ||  || \n" +
                        "                                        ||_// ||=|| || ||_// ||==  ||==  ((      ||      || \\/ || ||=||   ||   ((    ||==|| \n" +
                        "                                        ||    || || || || \\\\ ||    ||___  \\\\__   ||      ||    || || ||   ||    \\\\__ ||  || \n" +
                        "\n" +
                        "\n" +
                        "                                                                           Instructions\n" +
                        "\n" +
                        "                                            Chimp or Champ is a Java console game inspired by the Filipino Unggoy-Unggoyan. \n" +
                        "                                         The goal is to pair all cards and avoid being the last player with an unmatched one. \n" +
                        "                                           The player first selects two to four computer opponents, then the deck is shuffled, \n" +
                        "                                                       one card is hidden, and the rest are evenly distributed.\n" +
                        "                                                           Players immediately match any pairs in their hands. \n" +
                        "                                                          A coin toss decides who starts. If the player wins, \n" +
                        "\n" +
                        "                                                   they choose to draw from the left or right opponent; otherwise, \n" +
                        "                                               a random computer starts. Players take turns drawing cards to form pairs, \n" +
                        "                                       moving clockwise or counterclockwise. The last player with an unmatched card \n" +
                        "                                                   becomes the Chimp, and their last card must match the hidden one \n" +
                        "\n" +
                        "\n" +
                        "\n" +
                        "\n" +
                        "\n" +
                        "                                                             ─────── Press any key to continue ─────── \n" +
                        "                                  └─────────────────────────────────────────────────────────────────────────────────────────────┘" + ANSI_RESET;

        clearScreen();
        Scanner scanner = new Scanner(System.in);
        System.out.println(instructions);
        scanner.nextLine();
        main(new String[]{});
    }

    private static void distribute() throws IOException, InterruptedException {
        int barLength = 20;

        String dist =
                ANSI_BLUE + "			  	     ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░ \n" +
                        "			  	     ░░░░░░░░░░░░░░░░░░░░░░░█▀▄░▀█▀░█▀▀░▀█▀░█▀▄░▀█▀░█▀▄░█░█░▀█▀░▀█▀░█▀█░█▀▀░░░░░░░░░░░░░░░░░░░░░░░ \n" +
                        "			  	     ░░░░░░░░░░░░░░░░░░░░░░░█░█░░█░░▀▀█░░█░░█▀▄░░█░░█▀▄░█░█░░█░░░█░░█░█░█░█░░░░░░░░░░░░░░░░░░░░░░░ \n" +
                        "			  	     ░░░░░░░░░░░░░░░░░░░░░░░▀▀░░▀▀▀░▀▀▀░░▀░░▀░▀░▀▀▀░▀▀░░▀▀▀░░▀░░▀▀▀░▀░▀░▀▀▀░░░░░░░░░░░░░░░░░░░░░░░ \n" +
                        "			  	     ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░ ";

        loadingAudio("C:\\Program Files\\Java\\jdk-23\\bin\\loading2.wav");
        for (int i = 0; i <= barLength; i++) {
            clearConsole();

            System.out.println("\n" + "\n" + "                                    ┌──────────────────────────────────────────────────────────────────────────────────────────────┐ \n");
            System.out.println("\n" + "\n" + "\n" + dist + "\n" + "\n" + "									CARDS TO EACH PLAYER" + "\n" + "\n");
            System.out.print("								     [");

            for (int j = 0; j < i; j++) {
                System.out.print("#");
            }
            for (int j = i; j < barLength; j++) {
                System.out.print("-");
            }

            System.out.println("] " + (i * 5) + "%");
            System.out.println("\n" + "\n" + "\n" + "\n" + "                                    └─────────────────────────────────────────────────────────────────────────────────────────────┘");
            Thread.sleep(150);
        }

        clearScreen();
        System.out.println("\n" + "\n" + "                                    ┌──────────────────────────────────────────────────────────────────────────────────────────────┐ \n");
        System.out.println("\n" + "\n" + "\n" + dist + "\n" + "\n" + "								                DONE!" + "\n" + "\n");
        System.out.print("								     [####################] 100%");
        System.out.println("\n" + "\n" + "\n" + "\n" + "                                    └─────────────────────────────────────────────────────────────────────────────────────────────┘" + ANSI_RESET);
        clearScreen();
    }

    public static void shufflingA() throws IOException, InterruptedException {
        int barLength = 20;

        String shuffle =
                ANSI_BLUE + "			      	     ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░  \n" +
                        "                                     ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░█▀▀░█░█░█░█░█▀▀░█▀▀░█░░░▀█▀░█▀█░█▀▀░░░░░░░░░░░░░░░░░░░░░░░░░░░░░  \n" +
                        "                                     ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░▀▀█░█▀█░█░█░█▀▀░█▀▀░█░░░░█░░█░█░█░█░░░░░░░░░░░░░░░░░░░░░░░░░░░░░  \n" +
                        "                                     ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░▀▀▀░▀░▀░▀▀▀░▀░░░▀░░░▀▀▀░▀▀▀░▀░▀░▀▀▀░░░░░░░░░░░░░░░░░░░░░░░░░░░░░  \n" +
                        "			  	     ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░ "  ;

        loadingAudio("C:\\Program Files\\Java\\jdk-23\\bin\\loading2.wav");
        for (int i = 0; i <= barLength; i++) {
            clearConsole();

            System.out.println("\n" + "\n" + "                                    ┌──────────────────────────────────────────────────────────────────────────────────────────────┐ \n");
            System.out.println("\n" + "\n" + "\n" + shuffle + "\n" + "\n" + "								         SHUFFLING THE DECK" + "\n" + "\n");
            System.out.print("								     [");

            for (int j = 0; j < i; j++) {
                System.out.print("#");
            }
            for (int j = i; j < barLength; j++) {
                System.out.print("-");
            }

            System.out.println("] " + (i * 5) + "%");
            System.out.println("\n" + "\n" + "\n" + "\n" + "                                    └─────────────────────────────────────────────────────────────────────────────────────────────┘");
            Thread.sleep(150);
        }

        clearScreen();
        System.out.println("\n" + "\n" + "                                    ┌──────────────────────────────────────────────────────────────────────────────────────────────┐ \n");
        System.out.println("\n" + "\n" + "\n" + shuffle + "\n" + "\n" + "								                DONE!" + "\n" + "\n");

        System.out.print("								     [####################] 100%");
        System.out.println("\n" + "\n" + "\n" +  "\n" + "                                    └─────────────────────────────────────────────────────────────────────────────────────────────┘"+ ANSI_RESET);
        clearScreen();
    }

    public static void main(String[] args) throws InterruptedException, IOException {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        String title =
                "\n" +
                        "\n" +
                        ANSI_YELLOW + "                                  ┌──────────────────────────────────────────────────────────────────────────────────────────────┐ \n" +
                        "\n" +
                        "                                                                     ,aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa.                   \n" +
                        "                                                         __.+++??:   &__8&8&8&8&8&8&8&8&8&8&8&8&8&8&8&8&8&*:*8                   \n" +
                        "                                                    __.++%%?%?%??:   &l }8...............................88 '8                   \n" +
                        "                                                 sssss&&%%%%?%???:   &||88...............................8ss*8                   \n" +
                        "                                                 ?????% *%%?%?%??:   &8888...............................8&888                   \n" +
                        "                                                  %%%%% L*???%???:   &D.B8.............__,__.............8&888                   \n" +
                        "                                                   ::%%%?%%*Y?%??:   &&888.....--.  .-\"     \"-.  .--.....88888                   \n" +
                        "                                                    ??ll,+%?%%???:   &8&88.../ .. \\/  .-. .-.  \\/ .. \\...8&888                   \n" +
                        "                                                     %%%:%%%%?%?Y:   &&888..| |  '|  /   Y   \\  |'  | |..88888                   \n" +
                        "                                                      ::%?&:%?%??:   &8&88..| \\   \\  \\ 0 | 0 /  /   / |..888&8                   \n" +
                        "                                                       ?????%?%?     &&888...\\ '- ,\\.-\"`` ``\"-./, -' /...88888                   \n" +
                        "                                                        ?%???%??     &8&88....`'-' /_   ^ ^   _\\ '-'`....888&8                   \n" +
                        "                                                         ?%?::?%.    &&888........|  \\._   _./  |........888&8                   \n" +
                        "                                                          ???????:   &8&88........\\   \\ `~` /   /........88888                   \n" +
                        "                                                           ??:???:   &&888.........'._ '-=-' _.'.........88888                   \n" +
                        "                                                            ?::??:   &8&88............'~---~'............8' '8                   \n" +
                        "                                                             ????:   &&888...............................88.&8                   \n" +
                        "                                                              ???:   &s**8...............................8&888                   \n" +
                        "                                                               ?::   8&888...............................8&&88                   \n" +
                        "                                                                ::   88888...............................88888                   \n" +
                        "                                                                 :   8&888...............................8&**8                   \n" +
                        "                                                                 '   &s:88&8&8&8&8&8&8&8&8&8&8&8&8&8&8&888A8.8                   \n" +
                        "                                                                     Y&A88&8&8&8&8&8&8&8&8&8&8&8&:'8&8&888A888                   \n" +
                        "                                                                    :...........-                                                        \n" +
                        "                                                                     ****^^^''                                                           \n" +
                        "\n" + ANSI_RESET +
                        ANSI_MAGENTA + "                                          ____   ___  __ ____   ____  ____   ___ ______    ___  ___  ___  ______   ___ __  __ \n" +
                        "                                          || \\\\ // \\\\ || || \\\\ ||    ||     //   | || |    ||\\\\//|| // \\\\ | || |  //   ||  || \n" +
                        ANSI_RED + "                                          ||_// ||=|| || ||_// ||==  ||==  ((      ||      || \\/ || ||=||   ||   ((    ||==|| \n" +
                        ANSI_YELLOW + "                                          ||    || || || || \\\\ ||    ||___  \\\\__   ||      ||    || || ||   ||    \\\\__ ||  || \n" +
                        "\n" + ANSI_RESET +
                        ANSI_MAGENTA + "                                                                       Press 'A' to Start Game \n" +
                        ANSI_BLUE + "                                                                    Press 'B' to Game Instructions \n" +
                        ANSI_RED + "                                                                   Press 'C' to Open Game Settings \n" +
                        ANSI_YELLOW + "                                    └─────────────────────────────────────────────────────────────────────────────────────────────┘" + ANSI_RESET;

        String error =
                ANSI_RED + "\n" +
                        "                                                         ┌────────────────────────────────────────────────┐ \n" +
                        "\n" +
                        "                                                                 Unknown input. Please try again. \n" +
                        "\n" +
                        "                                                         └────────────────────────────────────────────────┘" + ANSI_RESET;


        String exit =
                ANSI_RED + "\n" +
                        "\n" +
                        "                                                         ┌────────────────────────────────────────────────┐ \n" +
                        "\n" +
                        "                                                                    Exiting game. Good bye! \n" +
                        "\n" +
                        "                                                         └────────────────────────────────────────────────┘" + ANSI_RESET;

        clearScreen();
        while (true) {
            System.out.println(title);
            char startKey = scanner.nextLine().toUpperCase().charAt(0);

            while (startKey != 'A' && startKey != 'B' && startKey != 'C' && startKey != 'X') {
                System.out.println(error);
                startKey = scanner.nextLine().toUpperCase().charAt(0);
            }

            switch (startKey) {
                case 'X':
                    System.out.println(exit);
                    System.exit(0);
                case 'A':
                    game(scanner);
                case 'B':
                    gameInstructions();
                    continue;
                case 'C':
                    gameSettings(scanner);
                    continue;
                default:
                    System.out.println(error);
            }
        }
    }

    private static void game(Scanner scanner) throws IOException, InterruptedException {
        Random random = new Random();


        String playerNo =
                ANSI_BLUE + "\n" +
                        "\n" +
                        "                                    ┌──────────────────────────────────────────────────────────────────────────────────────────────┐ \n" +
                        "\n" +
                        "                                                                     CHOOSE THE NUMBER OF OPPONENTS \n" +
                        "\n" +
                        ANSI_GREEN + "			 			     ┌──────────────────────┐" + ANSI_YELLOW +             "             ┌──────────────────────┐ \n" +
                        ANSI_GREEN + "						     │	  	            │" + ANSI_YELLOW +          "             │		         │ \n" +
                        ANSI_GREEN + "				    		     │     _____________    │" + ANSI_YELLOW +          "             │        ......        │ \n" +
                        ANSI_GREEN + "			        		     │     ||.-------.||    │" + ANSI_YELLOW +          "             │      ..      ..      │ \n" +
                        ANSI_GREEN + "			   			     │     ||         ||    │" + ANSI_YELLOW +          "             │     ..        ..     │ \n" +
                        ANSI_GREEN + "		        			     │     ||___.-.___||    │" + ANSI_YELLOW +          "             │      ..      ..      │ \n" +
                        ANSI_GREEN + "			      			     │     `----)-(----`    │" + ANSI_YELLOW +          "             │       ..    ..       │ \n" +
                        ANSI_GREEN + "		     			       	     │      __[=== o]___    │" + ANSI_YELLOW +          "             │    _,'        ',_    │ \n" +
                        ANSI_GREEN + "					      	     │     |:::::::::::|    │" + ANSI_YELLOW +          "             │   /              \\   │ \n" +
                        ANSI_GREEN + "			 		      	     │     `-=========-`    │" + ANSI_YELLOW +          "             │  /                \\  │ \n" +
                        ANSI_GREEN + "						     │                      │" + ANSI_YELLOW +          "             │		         │ \n" +
                        ANSI_GREEN + "				 		     └──────────────────────┘" + ANSI_YELLOW +          "             └──────────────────────┘ \n" +
                        ANSI_BLUE + "							     COMPUTER		  VS               PLAYER \n" +
                        "\n" +
                        "						     '2' : PLAYER VS COMPUTER VS COMPUTER \n" +
                        "						     '3' : PLAYER VS COMPUTER VS COMPUTER VS COMPUTER \n" +
                        "						     '4' : PLAYER VS COMPUTER VS COMPUTER VS COMPUTER VS COMPUTER\n" +
                        "						     '5' : TO GO BACK TO GAME MENU\n" +
                        "\n" +
                        "                                    └─────────────────────────────────────────────────────────────────────────────────────────────┘" + ANSI_RESET;

        String error =
                ANSI_RED + "\n" +
                        "                                                         ┌────────────────────────────────────────────────┐ \n" +
                        "\n" +
                        "                                                                 Unknown input. Please try again. \n" +
                        "\n" +
                        "                                                         └────────────────────────────────────────────────┘" + ANSI_RESET;

        //HOW MANY OPPONENTS
        clearScreen();
        System.out.println(playerNo);
        int opponents;
        while (true) {
            System.out.print("Choose the number of PLAYER opponents (2, 3, or 4): ");
            opponents = scanner.nextInt();

            if (opponents >= 2 && opponents <= 4) {
                System.out.print("Your opponents are ");
                for (int i = 1; i < opponents; i++) {
                    System.out.print("Player " + i + ", ");
                }
                System.out.println("Player " + opponents);
                break;
            } else if (opponents == 5) {
                main(new String[]{});
            } else {
                System.out.println(error);
            }
        }

        int totalPlayers = opponents + 1;  // NUMBER OF PLAYERS

        //CALL DECK OF CARDS
        String[] asciiDeck = createDeck();
        String[] allCards = asciiDeck;

        //DISPLAY  INITIAL DECK
        /*System.out.println("\nInitial Deck of Cards:");
        for (String card : allCards) {
            System.out.println(card); */
        displayDeckInRows(asciiDeck);

        //SHUFFLE CODE
        System.out.println("\nPress Enter to shuffle the deck.");
        scanner.nextLine();
        scanner.nextLine();  // PRESS THE OG ENTER

        // SHUFFLE THE DECK
        shufflingA();
        shuffleDeck(allCards, random);

        //DISPLAY THE SHUFFLED DECK AFTER THE OG ENTER
        System.out.println("\nShuffled Deck:");
        displayDeckInRows(allCards);

        //RANDOM PICK NG CARD FROM THE SHUFFLED DECK
        String chosenCard = pickRandomCard(allCards, random);

        //REMOVE THE CHOSEN CARD FROM THE DECK
        String[] remainingCards = new String[allCards.length - 1];
        int index = 0;
        for (int i = 0; i < allCards.length; i++) {
            if (!allCards[i].equals(chosenCard)) {
                remainingCards[index++] = allCards[i];
            }
        }

        //PICK ONE RANDOM CARD
        String back =
                ANSI_BLUE + "┌──────────┐ \n" +
                        "│▓▓▓▓▓▓▓▓▓▓│ \n" +
                        "│▓▓▓▓▓▓▓▓▓▓│ \n" +
                        "│▓▓▓▓▓▓▓▓▓▓│ \n" +
                        "│▓▓▓▓▓▓▓▓▓▓│ \n" +
                        "│▓▓▓▓▓▓▓▓▓▓│ \n" +
                        "│▓▓▓▓▓▓▓▓▓▓│ \n" +
                        "└──────────┘" + ANSI_RESET;
        System.out.println("\nPress Enter to pick a random card.");
        scanner.nextLine();  // OG ENTER
        System.out.println(back);

        System.out.println("The random card is now hidden.");
        scanner.nextLine();

        //DISPLAY OF CARD HIDDEN
        System.out.println("\nCard Hidden: " + "\n" + back);

        System.out.println("\n" + "\n" + "Press Enter to shuffle cards.");

        //SHUFFLE REMAINING CARD
        shuffleDeck(remainingCards, random);
        shufflingA();

        // DISPLAY  SHUFFLED CARD(51 CARDS REMAINING)
        System.out.println("\nShuffled Remaining Deck:");
        displayDeckInRows(remainingCards);

        //ALLOCATING THE CARDS TO EACH PLAYERS
        System.out.println("\nPress Enter to allocate the cards.");
        scanner.nextLine();  // OG ENTER
        distribute();

        //DEALING THE CARDS FROM SHUFFLED DECK OF CARD(51 CARDS)
        int cardsPerPlayer = remainingCards.length / totalPlayers;                // DIVIDE CARDS FOR EACH PLAYER
        int extraCards = remainingCards.length % totalPlayers;                     // FOR EXTRA CARD

        // ARRAY FOR TOTAL CARDS BASED SA NUMBER NG PLAYERS
        String[][] playerCards = new String[totalPlayers][];

        int cardIndexForDeal = 0; // REMAINING CARDS ARE ASSIGNED TO THE PLAYERS

        // ALLOCATE BASE NG CARD (EQUALLY INAALLOCATE)
        for (int player = 0; player < totalPlayers; player++) {
            int numCardsForPlayer = cardsPerPlayer;
            playerCards[player] = new String[numCardsForPlayer];
            for (int card = 0; card < numCardsForPlayer; card++) {
                playerCards[player][card] = remainingCards[cardIndexForDeal++];
            }
        }

        // RAMDOMLY ALLOCATE THE EXTRA CARD TO THE PLAYERS(IF NEEDED)
        for (int i = 0; i < extraCards; i++) {
            int randomPlayer = random.nextInt(totalPlayers); // PICKING A RANDOM PLAYER FOR THE EXTRA CARD

            // FIND THE NEXT AVAIL INDEX FOR THAT PLAYER(EXTRA CARD TO GIVE TO WHO) THEN AASSIGN ASSIGN EXTRA CARD TO THEM
            int numCardsForPlayer = playerCards[randomPlayer].length;
            String[] updatedCards = new String[numCardsForPlayer + 1];
            System.arraycopy(playerCards[randomPlayer], 0, updatedCards, 0, numCardsForPlayer);
            updatedCards[numCardsForPlayer] = remainingCards[cardIndexForDeal++];
            playerCards[randomPlayer] = updatedCards;  // UPDATE OF CARDS TO PLAYER TO GIVE EXTRA CARD
        }

        //GAME LOOP
        boolean gameContinues = true;
        int currentPlayer = 0;
        while (gameContinues) {

            // DISPLAY ALL CARDS INITIALLY
            System.out.println("\n----------------------------------------");
            System.out.println("Your cards:");
            for (int i = 0; i < playerCards[0].length; i++) {
                System.out.println(i + ": " + "\n" + playerCards[0][i]);
            }

            System.out.println();
            System.out.println("----------------------------------------");

            // INITIAL PAIR CHECK
            System.out.println("\n========================================");
            System.out.println("Check for duplicates in your hand:");
            System.out.println("Look for same value cards (index based)");
            System.out.println("Enter '-1' when finished");
            System.out.println("========================================\n");

            // ARRAY TO TRACK REMOVED CARDS
            boolean[][] removedCards = new boolean[totalPlayers][];
            for (int i = 0; i < totalPlayers; i++) {
                removedCards[i] = new boolean[playerCards[i].length];
            }

            // USER PAIR CHECKING
            while (true) {
                System.out.print("Enter first card number (or '-1' to finish): ");

                int first;
                try {
                    first = scanner.nextInt();

                    if (first == -1) {
                        break;
                    }

                    System.out.print("Enter second card number: ");
                    int second = scanner.nextInt();
                    scanner.nextLine();

                    if (first < 0 || first >= playerCards[0].length ||
                            second < 0 || second >= playerCards[0].length) {
                        System.out.println("Those numbers are not valid! Try again.");
                        continue;
                    }

                    String card1 = playerCards[0][first].split(" ")[0];
                    String card2 = playerCards[0][second].split(" ")[0];

                    if (card1.equals(card2)) {
                        System.out.println("\n========================================");
                        System.out.println("Found a pair!");
                        System.out.println("Removing: \n" + playerCards[0][first]);
                        System.out.println(playerCards[0][second]);
                        System.out.println("\n========================================");
                        removedCards[0][first] = true;
                        removedCards[0][second] = true;
                    } else {
                        System.out.println("Those cards don't match! Try again.");
                    }
                } catch (Exception e) {
                    System.out.println("Please enter valid numbers!");
                    scanner.nextLine();
                }
            }

            // COMP PAIR CHECKING
            for (int player = 1; player < totalPlayers; player++) {
                System.out.println("\nPlayer " + player + " is checking for pairs...");

                for (int i = 0; i < playerCards[player].length; i++) {
                    if (removedCards[player][i]) continue;

                    String card1 = playerCards[player][i].split(" ")[0];

                    for (int j = i + 1; j < playerCards[player].length; j++) {
                        if (removedCards[player][j]) continue;

                        String card2 = playerCards[player][j].split(" ")[0];

                        if (card1.equals(card2)) {
                            System.out.println("Player found a pair:");
                            System.out.println(playerCards[player][i]);
                            System.out.println(playerCards[player][j]);
                            removedCards[player][i] = true;
                            removedCards[player][j] = true;
                            break;
                        }
                    }
                }
            }

            // NEW-HANDS WITHOUT PAIRS
            for (int player = 0; player < totalPlayers; player++) {
                int unpaired = 0;
                for (int i = 0; i < playerCards[player].length; i++) {
                    if (!removedCards[player][i]) unpaired++;
                }

                String[] newHand = new String[unpaired];
                int indexz = 0;
                for (int i = 0; i < playerCards[player].length; i++) {
                    if (!removedCards[player][i]) {
                        newHand[indexz++] = playerCards[player][i];
                    }
                }
                playerCards[player] = newHand;
            }

            // DISPLAY FINAL HAND OF USER NOT INCLUDE COMP
            System.out.println("\n========================================");
            System.out.println("Your FINAL hand:");
            for (int i = 0; i < playerCards[0].length; i++) {
                System.out.println(i + ": \n" + playerCards[0][i]);
            }
            System.out.println("========================================");

            // COIN TOSS
            String head =
                    ANSI_YELLOW + "             %%%%%%%%%%%%       \n" +
                            "          %%%%          %%%%   \n" +
                            "         %%%    .-'~\"-.   %%% \n" +
                            "       %%%     / `-    \\    %%% \n" +
                            "      %%      />  `.  -.|     %% \n" +
                            "      %%     /_     '-.__)    %% \n" +
                            "      %%     |-  _.' \\ |      %% \n" +
                            "      %%     `~~;     \\\\      %% \n" +
                            "       %%%    /      \\\\)    %%% \n" +
                            "         %%%  '.___.-'`    %%% \n" +
                            "          %%%%          %%%% \n" +
                            "             %%%%%%%%%%%%       " + ANSI_RESET;

            String tail =
                    ANSI_YELLOW + "		 %%%%%%%%%%%% \n" +
                            "	      %%%%          %%%% \n" +
                            "	    %%%    .~~-.      %%% \n" +
                            "	  %%%     /  ,__`)      %%% \n" +
                            "	 %%      |    \\o/|'-.     %% \n" +
                            "	 %%      |       /  ,\\    %% \n" +
                            "	 %%	 |      ('--./    %% \n" +
                            "	 %%	 /       \\        %% \n" +
                            "	  %%%	/  ,  , , \\     %%% \n" +
                            "	    %%% `-'--'--'-'   %%% \n" +
                            "             %%%%           %%%% \n" +
                            "	        %%%%%%%%%%%% " + ANSI_RESET;

            if (currentPlayer == 0) {
                int userCall;
                while (true) {
                    try {
                        System.out.println("\n========================================");
                        System.out.println("Call it! Enter 1 for HEADS or 2 for TAILS:");
                        userCall = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("========================================");
                        if (userCall == HEADS || userCall == TAILS) {
                            break;
                        }
                        System.out.println("Invalid choice. Please enter 1 or 2");
                    } catch (Exception e) {
                        System.out.println("Invalid input. Please enter a number.");
                        scanner.nextLine();
                    }
                }

                int result = random.nextInt(2) + 1;
                System.out.println("You called " + (userCall == HEADS ? "HEADS" : "TAILS") + "!");
                System.out.println("Press any key to toss the coin.");
                scanner.nextLine();
                coinToss();
                if (result == HEADS) {
                    System.out.println(head);
                } else if (result == TAILS) {
                    System.out.println(tail);
                }
                System.out.println("You flipped " + (result == HEADS ? "HEADS" : "TAILS") + "!\n");

                if (result == userCall) {
                    System.out.println("You won the toss!\n");
                    // IF USER WIN ALLOW TO CHOOSE WHO PLAYER TO TAKE CARD FROM
                    int opponent = chooseOpponent(scanner, playerCards);
                    handleUserTurn(scanner, playerCards, opponent);

                    // MOVE TO NEXT PLAYER, CONTINUE
                    currentPlayer = 1;

                    // CONTINUE GAM WITH NORMAL SEQUENCE
                    while (gameContinues) {

                        // COMPUTER TURN
                        if (currentPlayer != 0) {
                            int nextPlayer = (currentPlayer + 1) % totalPlayers;
                            System.out.println("\nPlayer " + currentPlayer + " takes a card from Player " + nextPlayer);

                            int randomCard = random.nextInt(playerCards[nextPlayer].length);
                            String pickedCard = playerCards[nextPlayer][randomCard];
                            System.out.println("Picked card: \n" + pickedCard);

                            playerCards[currentPlayer] = addCardToHand(playerCards[currentPlayer], pickedCard);
                            playerCards[nextPlayer] = removeCardFromHand(playerCards[nextPlayer], randomCard);

                            // AUTO CHECK PAIRING FOR COMP
                            boolean pairFound = checkComputerPairs(playerCards, currentPlayer);
                            System.out.println("Matches: " + (pairFound ? "Pair made." : "No pair made."));
                            System.out.println("Total cards left for Player " + currentPlayer + ": " + playerCards[currentPlayer].length);
                            System.out.println();
                        } else {
                            // USER TURN, AUTO TAKE FROM NEXT PLAYER
                            int nextPlayer = (currentPlayer + 1) % totalPlayers;
                            handleUserTurn(scanner, playerCards, nextPlayer);
                        }

                        // CHECK FOR WINNERS
                        if (checkForWinner(playerCards, totalPlayers, chosenCard)) {
                            // ONLY END IF PLAYER IS LEFT W/ ONE CARD
                            if (getPlayersWithCards(playerCards) == 1) {
                                gameContinues = false;
                                break;
                            }
                        }

                        // MOVE TO NEXT PLAYER
                        do {
                            currentPlayer = (currentPlayer + 1) % totalPlayers;
                        } while (playerCards[currentPlayer].length == 0); // SKIP DONE PLAYERS
                    }
                } else {

                    // IF COMP WINS TOSS
                    currentPlayer = random.nextInt(totalPlayers - 1) + 1;
                    System.out.println("Player " + currentPlayer + " wins the toss!\n");

                    // CONTINUE GAME WITH COMP TURNS
                    while (gameContinues) {
                        if (currentPlayer == 0) {
                            // USER TURN, AUTO TAKE FROM NEXT PLAYER
                            int nextPlayer = (currentPlayer + 1) % totalPlayers;
                            handleUserTurn(scanner, playerCards, nextPlayer);
                        } else {
                            // COMP TURN
                            int opponent = (currentPlayer + 1) % totalPlayers;
                            System.out.println("\nPlayer " + currentPlayer + " takes a card from Player " + opponent);

                            int randomCard = random.nextInt(playerCards[opponent].length);
                            String pickedCard = playerCards[opponent][randomCard];
                            System.out.println("Picked card: \n" + pickedCard);

                            playerCards[currentPlayer] = addCardToHand(playerCards[currentPlayer], pickedCard);
                            playerCards[opponent] = removeCardFromHand(playerCards[opponent], randomCard);

                            // AUTO CHECK PAIRS FOR COMP
                            boolean pairFound = checkComputerPairs(playerCards, currentPlayer);
                            System.out.println("Matches: " + (pairFound ? "Pair made." : "No pair made."));
                            System.out.println("Total cards left for Player " + currentPlayer + ": " + playerCards[currentPlayer].length);
                            System.out.println();
                        }

                        // CHECK FOR WINNERS
                        if (checkForWinner(playerCards, totalPlayers, chosenCard)) {
                            // ONLY END IF PLAYER HAS 1 CARD
                            if (getPlayersWithCards(playerCards) == 1) {
                                gameContinues = false;
                                break;
                            }
                        }

                        // MOVE TO NEXT PLAYER
                        currentPlayer = (currentPlayer + 1) % totalPlayers;
                    }
                }
            }

            // CHECK WINNERS
            for (int i = 0; i < totalPlayers; i++) {
                if (isPlayerFinished(playerCards[i])) {
                    if (i == 0) {
                        System.out.println("Congratulations! You have paired all your cards and won the game!");
                    } else {
                        System.out.println("Player " + i + " has paired all their cards and won the game!");
                    }
                    gameContinues = false;
                    break;
                }
            }
            // MOVE TO NEXT IF PLAYER CONTINUES
            if (gameContinues) {
                currentPlayer = (currentPlayer + 1) % totalPlayers;
            }
        }
    }


    // TOSS COIN METHOD
    public static void flip(Scanner input, Random random, String[][] playerCards) throws InterruptedException {
        String head =
                "\n" +
                        "             %%%%%%%%%%%%       \n" +
                        "          %%%%          %%%%   \n" +
                        "         %%%    .-'~\"-.   %%% \n" +
                        "       %%%     / `-    \\    %%% \n" +
                        "      %%      />  `.  -.|     %% \n" +
                        "      %%     /_     '-.__)    %% \n" +
                        "      %%     |-  _.' \\ |      %% \n" +
                        "      %%     `~~;     \\\\      %% \n" +
                        "       %%%    /      \\\\)    %%% \n" +
                        "         %%%  '.___.-'`    %%% \n" +
                        "          %%%%          %%%% \n" +
                        "             %%%%%%%%%%%%       \n";

        String tail =
                "\n" +
                        "		 %%%%%%%%%%%% \n" +
                        "	      %%%%          %%%% \n" +
                        "	    %%%    .~~-.      %%% \n" +
                        "	  %%%     /  ,__`)      %%% \n" +
                        "	 %%      |    \\o/|'-.     %% \n" +
                        "	 %%      |       /  ,\\    %% \n" +
                        "	 %%	 |      ('--./    %% \n" +
                        "	 %%	 /       \\        %% \n" +
                        "	  %%%	/  ,  , , \\     %%% \n" +
                        "	    %%% `-'--'--'-'   %%% \n" +
                        "             %%%%           %%%% \n" +
                        "	        %%%%%%%%%%%%         \n";
        Scanner scanner = new Scanner(System.in);
        int userCall;

        while (true) {
            try {
                System.out.println("\n========================================");
                System.out.println("Call it! Enter 1 for HEADS or 2 for TAILS:");
                userCall = input.nextInt();
                input.nextLine(); // Consume newline
                System.out.println("========================================");
                if (userCall == HEADS || userCall == TAILS) {
                    break;
                }
                System.out.println("Invalid choice. Please enter 1 or 2");
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                input.nextLine();
            }
        }

        System.out.println("\n========================================");
        System.out.println("You called " + (userCall == HEADS ? "HEADS" : "TAILS") + "!");
        int result = random.nextInt(2) + 1;
        System.out.println("Press any key to toss the coin.");
        scanner.nextLine();
        coinToss();
        if (result == HEADS) {
            System.out.println(head);
        } else if (result == TAILS) {
            System.out.println(tail);
        }
        System.out.println("You flipped " + (result == HEADS ? "HEADS" : "TAILS") + "!");
        System.out.println("\n========================================");

        if (result == userCall) {
            System.out.println("You won the toss!");
            winnerIndex = 0; // Reset winnerIndex for user
            promptForCard(input, playerCards, random, 0);  // CALL METHOD FOR PICKING OPPONENT AND CARD
        } else {
            winnerIndex = random.nextInt(playerCards.length - 1) + 1;  // IF COMP WINS
            System.out.println("Player " + winnerIndex + " wins the toss!");
            promptForCard(input, playerCards, random, winnerIndex);
        }
    }

    public static void promptForCard(Scanner input, String[][] newHands, Random random, int winner) {
        int opponent;

        if (winner == 0) {  // IF USER WINS
            while (true) {
                System.out.println("\n========================================");
                System.out.println("Select an opponent to draw a card from:");
                for (int i = 1; i < newHands.length; i++) {
                    if (newHands[i].length > 0) {
                        System.out.println(i + ". Player " + i + " (Cards Available: " + newHands[i].length + ")");
                    }
                }
                System.out.println("========================================");
                System.out.print("> ");

                opponent = input.nextInt();
                input.nextLine();
                if (opponent >= 1 && opponent < newHands.length && newHands[opponent].length > 0) {
                    break;
                }
                System.out.println("Invalid choice. Select a valid opponent with available cards.");
            }

            // USER MANUALLY PICKING CARDS FROM OPPONENT
            pickCardFromOpponentManually(input, newHands, winner, opponent);
        } else {
            // IF COMP WINS RANDOMPLY SELECT A CARD AUTO
            do {
                opponent = random.nextInt(newHands.length);
            } while (opponent == winner || newHands[opponent].length == 0);

            // COMP PICKS RANDOM CARD FROM OPPONENT
            pickCardFromOpponentRandomly(newHands, random, winner, opponent);
        }
    }

    // USER MANUALLY PICKS CARD FROM OPPONENT
    public static void pickCardFromOpponentManually(Scanner input, String[][] newHands, int winner, int opponent) {
        System.out.println("\n========================================");
        System.out.println("Player " + opponent + " has " + newHands[opponent].length + " cards.");
        System.out.println("Select a card index from 0 to " + (newHands[opponent].length - 1) + " to take.");
        System.out.println("========================================");

        int selectedIndex;
        while (true) {
            System.out.print("> ");
            selectedIndex = input.nextInt();
            input.nextLine();
            if (selectedIndex >= 0 && selectedIndex < newHands[opponent].length) {
                break;
            }
            System.out.println("Invalid index. Choose a number between 0 and " + (newHands[opponent].length - 1));
        }

        // Pick the selected card
        String pickedCard = newHands[opponent][selectedIndex];

        System.out.println("\n========================================");
        System.out.println("You picked a card from Player " + opponent);
        System.out.println("Selected Card: " + pickedCard);
        System.out.println("========================================");

        // ADD DRAWN CARD TO WINNER HAND
        newHands[winner] = addCardToHand(newHands[winner], pickedCard);

        // REMOVE CARD FROM OPPONENT
        newHands[opponent] = removeCardFromHand(newHands[opponent], selectedIndex);

        // DISPLAY UPDATED HAND OF USER
        System.out.println("\nYour updated hand:");
        for (String card : newHands[winner]) {
            System.out.println("  " + card);
        }

        // CHECK FOR PAIRS AFTER DRAWING CARD
        boolean pairMade = checkForPairs(input, newHands, winner);
        if (pairMade) {
            System.out.println("Matches: Pair made!");
        } else {
            System.out.println("Matches: No pair made.");
        }
    }

    // IF COMP WINS METHOD
    public static void pickCardFromOpponentRandomly(String[][] newHands, Random random, int winner, int opponent) {
        int randomCardIndex = random.nextInt(newHands[opponent].length); // Renamed variable
        String pickedCard = newHands[opponent][randomCardIndex];

        System.out.println("\n========================================");
        System.out.println("Player " + winner + " picked a card from Player " + opponent);
        System.out.println("Selected Card: " + pickedCard);
        System.out.println("========================================");

        // ADD DRAWN CARD TO WINNER HAND
        newHands[winner] = addCardToHand(newHands[winner], pickedCard);

        //  REMOVE CARD FROM OPPONENT
        newHands[opponent] = removeCardFromHand(newHands[opponent], randomCardIndex);
    }

    // METHOD TO ADD NEW CARD TO WINNER HAND
    public static String[] addCardToHand(String[] hand, String newCard) {
        String[] newHand = new String[hand.length + 1];
        System.arraycopy(hand, 0, newHand, 0, hand.length);
        newHand[hand.length] = newCard;
        return newHand;
    }

    // METHOD TO REMOVE CARD FROM OPPONENT HAND
    public static String[] removeCardFromHand(String[] hand, int index) {
        if (hand.length == 0) return hand;

        String[] newHand = new String[hand.length - 1];
        int j = 0;
        for (int i = 0; i < hand.length; i++) {
            if (i != index) {
                newHand[j++] = hand[i];
            }
        }
        return newHand;
    }

    // SHUFFLE DECK METHOD
    public static void shuffleDeck(String[] deck, Random random) {
        int n = deck.length;
        for (int i = 0; i < n; i++) {
            int randomIndex = i + random.nextInt(n - i);
            String temp = deck[i];
            deck[i] = deck[randomIndex];
            deck[randomIndex] = temp;
        }
    }

    // RANDOM PICK OF CARD METHOD
    public static String pickRandomCard(String[] deck, Random random) {
        int randomIndex = random.nextInt(deck.length);
        return deck[randomIndex];
    }

    // DECK OF CARDS METHOD
    public static String[] createDeck() {
        String[] suits = {"H", "D", "C", "S"}; // ASCII suits
        String[] values = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};

        String[] allCards = new String[52];
        int cardIndex = 0;

        for (String suit : suits) {
            for (String value : values) {
                allCards[cardIndex++] = drawCard(value, suit);
            }
        }
        return allCards;
    }

    public static String drawCard(String value, String suit) {
        return
                ANSI_WHITE + "███████████ \n" +
                        "█"+ WHITE_BG + RED_BOLD+ (value.length() == 2 ? value : value + " ") + ANSI_RESET + ANSI_WHITE +"████████ \n" +
                        "███████████ \n" +
                        "█████" + WHITE_BG + RED_BOLD + suit +  ANSI_RESET + ANSI_WHITE + "█████ \n" +
                        "███████████ \n" +
                        "████████" + WHITE_BG + RED_BOLD + (value.length() == 2 ? value : " " + value) + ANSI_RESET+ ANSI_WHITE + "█ \n" +
                        "███████████ \n";
    }

    public static void displayDeckInRows(String[] deck) {
        int cardsPerRow = 13;

        for (int i = 0; i < deck.length; i += cardsPerRow) {
            String[] lines = new String[7];
            for (int j = 0; j < 7; j++) lines[j] = "";

            for (int j = 0; j < cardsPerRow && (i + j) < deck.length; j++) {
                String[] cardLines = deck[i + j].split("\n");
                for (int k = 0; k < 7; k++) {
                    lines[k] += cardLines[k] + "  ";
                }
            }

            // Print the row of 4 cards
            for (String line : lines) {
                System.out.println(line);
            }
            System.out.println();
        }
    }

    // CHECK IF PLAYER FINISH PAIRING ALL CARDS
    public static boolean isPlayerFinished(String[] playerCards) {
        for (String card : playerCards) {
            if (card != null) {
                return false; // IF PLAYER HAS STILL CARD LEFT
            }
        }
        return true; // PLAYER FINISHED
    }

    // CHECK PAIRS IN PLAYERS HAND METHOD
    public static boolean checkForPairs(Scanner input, String[][] playerCards, int playerIndex) {
        System.out.println("\n========================================");
        System.out.println("Check for duplicates in your hand:");
        System.out.println("Look for same value cards (index based)");
        System.out.println("Enter '-1' when finished");
        System.out.println("========================================\n");

        boolean[] removedCards = new boolean[playerCards[playerIndex].length];
        boolean pairFound = false; // TRACK IF PAIR ID FOUND

        while (true) {
            System.out.print("Enter first card number (or '-1' to finish): ");

            int first;
            try {
                first = input.nextInt();
                input.nextLine();


                if (first == -1) {
                    break;
                }

                System.out.print("Enter second card number: ");
                int second = input.nextInt();
                input.nextLine();

                // CHECK NUMS VALIDITY
                if (first < 0 || first >= playerCards[playerIndex].length ||
                        second < 0 || second >= playerCards[playerIndex].length) {
                    System.out.println("Those numbers are not valid! Try again.");
                    continue;
                }

                // CHECK IF CARDS MATCH
                String card1 = playerCards[playerIndex][first].split(" ")[0];
                String card2 = playerCards[playerIndex][second].split(" ")[0];

                // IF PAIR FOUND, PRINT AND REMOVE
                if (card1.equals(card2)) {
                    System.out.println("\n========================================");
                    System.out.println("Found a pair!");
                    System.out.println("Removing: \n" + playerCards[playerIndex][first]);
                    System.out.println(playerCards[playerIndex][second]);
                    System.out.println("\n========================================");
                    removedCards[first] = true;
                    removedCards[second] = true;
                    pairFound = true; // TRUE IF PAIR FOUND
                } else {
                    System.out.println("Those cards don't match! Try again.");
                }
            } catch (Exception e) {
                System.out.println("Please enter valid numbers!");
                input.nextLine();
            }
        }

        // UPDATE PLAYER HAND TO REMOVE PAIRED HARDS
        String[] newHand = new String[playerCards[playerIndex].length - countRemovedCards(removedCards)];
        int place = 0;
        for (int i = 0; i < playerCards[playerIndex].length; i++) {
            if (!removedCards[i]) {
                newHand[place++] = playerCards[playerIndex][i];
            }
        }
        playerCards[playerIndex] = newHand;

        // DISPLAY UPDATED HAND
        System.out.println("\n=== Updated Hand ===");
        for (String card : playerCards[playerIndex]) {
            if (card != null) { // DISPLAY NON NULL HANDS OR REMAINING
                System.out.println(card);
            }
        }
        return pairFound; // RETURN PAIR FOUND
    }

    // METHOD TO COUNT REMOVED CARDDS
    public static int countRemovedCards(boolean[] removedCards) {
        int count = 0;
        for (boolean removed : removedCards) {
            if (removed) count++;
        }
        return count;
    }

    // METHOD TO CHOOSE OPPONENT
    public static int chooseOpponent(Scanner input, String[][] newHands) {
        int opponent;
        while (true) {
            System.out.println("\nSelect an opponent to draw a card from:");
            for (int i = 1; i < newHands.length; i++) {
                if (newHands[i].length > 0) {
                    System.out.println(i + ". Player " + i + " (Cards Available: " + newHands[i].length + ")");
                }
            }
            System.out.print("> ");
            opponent = input.nextInt();
            input.nextLine();
            if (opponent >= 1 && opponent < newHands.length && newHands[opponent].length > 0) {
                break;
            }
            System.out.println("Invalid choice. Select a valid opponent with available cards.");
        }
        return opponent;
    }

    // METHOD TO REMOVE NULL HANDS FROM HAND
    public static String[] removeNullCards(String[] hand) {
        int validCards = 0;
        for (String card : hand) {
            if (card != null) validCards++;
        }

        String[] newHand = new String[validCards];
        int index = 0;
        for (String card : hand) {
            if (card != null) {
                newHand[index++] = card;
            }
        }
        return newHand;
    }

    // HANDLE USER RETURN
    private static void handleUserTurn(Scanner scanner, String[][] playerCards, int opponent) {
        // FIND NEXT AVAILABLE OPPONENT WITH HAND IF PREVIOUS ALREADY WON
        int nextOpponent = opponent;
        while (playerCards[nextOpponent].length == 0) {
            nextOpponent = (nextOpponent + 1) % playerCards.length;
        }

        System.out.println("\nPlayer 0 takes a card from Player " + nextOpponent);

        // SHOW ONLY INDICES FRO OPPONENT CARDS
        System.out.println("\nPlayer " + nextOpponent + "'s cards:");
        for (int i = 0; i < playerCards[nextOpponent].length; i++) {
            System.out.println(i + ": [?]");
        }

        //DEFAULT INPUT VALIDATION
        int selectedCard = -1;
        while (selectedCard < 0 || selectedCard >= playerCards[nextOpponent].length) {
            System.out.println("\nSelect a card index to take (0-" + (playerCards[nextOpponent].length - 1) + "):");
            try {
                selectedCard = scanner.nextInt();
                if (selectedCard < 0 || selectedCard >= playerCards[nextOpponent].length) {
                    System.out.println("Invalid input! Please select a number between 0 and " +
                            (playerCards[nextOpponent].length - 1));
                }
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a valid number.");
                scanner.nextLine();
            }
        }
        scanner.nextLine();

        String pickedCard = playerCards[nextOpponent][selectedCard];
        System.out.println("Picked card: " + pickedCard);

        playerCards[0] = addCardToHand(playerCards[0], pickedCard);
        playerCards[nextOpponent] = removeCardFromHand(playerCards[nextOpponent], selectedCard);

        // SHOW USER UPDATED HAND AND LOOK PAIR
        System.out.println("\nYour current hand:");
        for (int i = 0; i < playerCards[0].length; i++) {
            System.out.println(i + ": \n" + playerCards[0][i]);
        }

        boolean pairMade = checkForPairs(scanner, playerCards, 0);
        System.out.println("Matches: " + (pairMade ? "Pair made." : "No pair made."));
        System.out.println("Total cards left for Player 0: " + playerCards[0].length);
        System.out.println();
    }

    // CHECK COMP PAIRS
    private static boolean checkComputerPairs(String[][] playerCards, int player) {
        boolean pairFound = false;
        for (int i = 0; i < playerCards[player].length - 1; i++) {
            if (playerCards[player][i] == null) continue;
            for (int j = i + 1; j < playerCards[player].length; j++) {
                if (playerCards[player][j] == null) continue;
                String card1 = playerCards[player][i].split(" ")[0];
                String card2 = playerCards[player][j].split(" ")[0];
                if (card1.equals(card2)) {
                    System.out.println("\nPlayer " + player + " found a pair:");
                    System.out.println("Removing:\n" + playerCards[player][i]);
                    System.out.println(playerCards[player][j]);
                    playerCards[player][i] = null;
                    playerCards[player][j] = null;
                    pairFound = true;
                    break;
                }
            }
            if (pairFound) break;
        }
        playerCards[player] = removeNullCards(playerCards[player]);
        return pairFound;
    }

    // CHECK WINNER
    private static boolean checkForWinner(String[][] playerCards, int totalPlayers, String hiddenCard) {

        for (int i = 0; i < totalPlayers; i++) {
            if (playerCards[i].length == 0) {
                // WINNER MESSAGE
                System.out.println("\n========================================");
                if (i == 0) {
                    win();
                } else {
                    lose();
                }

                // FIND LAST PAIRED CARDS
                String lastCard = "";
                int lastCardPlayer = -1;
                for (int j = 0; j < totalPlayers; j++) {
                    if (j != i && playerCards[j].length > 0) {
                        for (String card : playerCards[j]) {
                            if (card.split(" ")[0].equals(hiddenCard.split(" ")[0])) {
                                lastCard = card;
                                lastCardPlayer = j;
                                break;
                            }
                        }
                    }
                }

                // DISPLAY LAST CARD AND HIDDEN
                String back =
                        ANSI_BLUE + "┌──────────┐ \n" +
                                "│▓▓▓▓▓▓▓▓▓▓│ \n" +
                                "│▓▓▓▓▓▓▓▓▓▓│ \n" +
                                "│▓▓▓▓▓▓▓▓▓▓│ \n" +
                                "│▓▓▓▓▓▓▓▓▓▓│ \n" +
                                "│▓▓▓▓▓▓▓▓▓▓│ \n" +
                                "└──────────┘" + ANSI_RESET;
                if (!lastCard.isEmpty()) {
                    System.out.println("Player " + lastCardPlayer + "'s last card: \n" + lastCard);
                }
                System.out.println("Hidden card was: \n" + hiddenCard);
                System.out.println(back);
                System.out.println("========================================");
                System.exit(0);  // TTERMINATE
                return true;
            }
        }

        // COUNT PLAYERS STILL IN GAME
        int playersWithCards = 0;
        int lastPlayerWithCards = -1;
        for (int i = 0; i < totalPlayers; i++) {
            if (playerCards[i].length > 0) {
                playersWithCards++;
                lastPlayerWithCards = i;
            }
        }

        //IF ONLY ONE PLAYER LEFT WITH ONE CARD
        if (playersWithCards == 1 && playerCards[lastPlayerWithCards].length == 1) {
            System.out.println("\n========================================");
            System.out.println("Game Over! Only one card remains:");
            System.out.println("Player " + lastPlayerWithCards + "'s last card: " +
                    playerCards[lastPlayerWithCards][0]);
            System.out.println("Hidden card was: " + hiddenCard);
            System.out.println("========================================");
            System.exit(0);
            return true;
        }

        return false;
    }

    private static int getPlayersWithCards(String[][] playerCards) {
        int count = 0;
        for (String[] hand : playerCards) {
            if (hand.length > 0) count++;
        }
        return count;
    }
}