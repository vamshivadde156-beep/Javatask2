// this is fiveth question ans
    abstract class Bangolore {
        void start() {  // normal method
            System.out.println("train is starting 7:00 PM at  Bangolore ...");
        }
    }

    class HydrabadiExpress extends Bangolore{
        void end() {
            System.out.println("reached 12:00 AM at hydrabad...");
        }
    }

    public class Train {
        public static void main(String[] args) {
            HydrabadiExpress he = new HydrabadiExpress ();
            he.start();
            he.end();
        }
    }

