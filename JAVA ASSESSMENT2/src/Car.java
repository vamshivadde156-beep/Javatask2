//this is fourth question ans

    abstract class RawMaterials {
        abstract void engine();
        abstract void color();
        abstract void tyres();
        abstract void capacity();
        abstract void fuel();//  all abstract method
    }

    class Stracture extends RawMaterials {
        @Override
        void engine() {
            System.out.println("200cc engine");
        }
        @Override
        void color() {
            System.out.println("Block color");
        }
        @Override
        void tyres() {
            System.out.println("MRF");
        }
        @Override
        void capacity() {
            System.out.println("Seven seat capacity");
        }
        @Override
        void fuel() {
            System.out.println("Diesel");
        }
    }

    public class Car{
        public static void main(String[] args) {
            RawMaterials rm = new Stracture();
            rm.engine();
            rm.color();
            rm.capacity();
            rm.fuel();

        }
    }

