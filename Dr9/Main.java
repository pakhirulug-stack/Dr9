package Dr9;

public class Main {

    // ====== FACADE PATTERN ======

    static class TV {
        void on() { System.out.println("TV ON"); }
        void off() { System.out.println("TV OFF"); }
        void setChannel(int ch) { System.out.println("TV channel: " + ch); }
    }

    static class AudioSystem {
        void on() { System.out.println("Audio ON"); }
        void off() { System.out.println("Audio OFF"); }
        void setVolume(int v) { System.out.println("Volume: " + v); }
    }

    static class DVDPlayer {
        void play() { System.out.println("DVD playing"); }
        void pause() { System.out.println("DVD pause"); }
        void stop() { System.out.println("DVD stop"); }
    }

    static class GameConsole {
        void on() { System.out.println("Console ON"); }
        void playGame() { System.out.println("Game started"); }
    }

    static class HomeTheaterFacade {
        private TV tv;
        private AudioSystem audio;
        private DVDPlayer dvd;
        private GameConsole console;

        public HomeTheaterFacade(TV tv, AudioSystem audio, DVDPlayer dvd, GameConsole console) {
            this.tv = tv;
            this.audio = audio;
            this.dvd = dvd;
            this.console = console;
        }

        void watchMovie() {
            System.out.println("\n--- Watch Movie ---");
            tv.on();
            tv.setChannel(1);
            audio.on();
            audio.setVolume(20);
            dvd.play();
        }

        void playGame() {
            System.out.println("\n--- Play Game ---");
            tv.on();
            audio.on();
            console.on();
            console.playGame();
        }

        void listenMusic() {
            System.out.println("\n--- Listen Music ---");
            tv.on();
            audio.on();
            audio.setVolume(15);
        }

        void offAll() {
            System.out.println("\n--- Turn Off ---");
            dvd.stop();
            audio.off();
            tv.off();
        }

        void setVolume(int v) {
            audio.setVolume(v);
        }
    }

    // ====== COMPOSITE PATTERN ======

    interface FileSystemComponent {
        void display(String indent);
        int getSize();
    }

    static class File implements FileSystemComponent {
        private String name;
        private int size;

        public File(String name, int size) {
            this.name = name;
            this.size = size;
        }

        public void display(String indent) {
            System.out.println(indent + "File: " + name + " (" + size + ")");
        }

        public int getSize() {
            return size;
        }
    }

    static class Directory implements FileSystemComponent {
        private String name;
        private java.util.List<FileSystemComponent> children = new java.util.ArrayList<>();

        public Directory(String name) {
            this.name = name;
        }

        public void add(FileSystemComponent comp) {
            if (!children.contains(comp)) {
                children.add(comp);
            }
        }

        public void remove(FileSystemComponent comp) {
            children.remove(comp);
        }

        public void display(String indent) {
            System.out.println(indent + "Directory: " + name);
            for (FileSystemComponent c : children) {
                c.display(indent + "  ");
            }
        }

        public int getSize() {
            int total = 0;
            for (FileSystemComponent c : children) {
                total += c.getSize();
            }
            return total;
        }
    }

    // ====== MAIN ======

    public static void main(String[] args) {

        // ===== Facade usage =====
        TV tv = new TV();
        AudioSystem audio = new AudioSystem();
        DVDPlayer dvd = new DVDPlayer();
        GameConsole console = new GameConsole();

        HomeTheaterFacade home = new HomeTheaterFacade(tv, audio, dvd, console);

        home.watchMovie();
        home.playGame();
        home.listenMusic();
        home.setVolume(10);
        home.offAll();

        // ===== Composite usage =====
        System.out.println("\n=== File System ===");

        Directory root = new Directory("Root");

        File f1 = new File("file1.txt", 100);
        File f2 = new File("file2.txt", 200);

        Directory folder1 = new Directory("Folder1");
        Directory folder2 = new Directory("Folder2");

        folder1.add(new File("file3.txt", 300));
        folder2.add(new File("file4.txt", 400));

        root.add(f1);
        root.add(f2);
        root.add(folder1);
        root.add(folder2);

        root.display("");

        System.out.println("Total size: " + root.getSize());
    }
}