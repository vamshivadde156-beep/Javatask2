 //this is second question ans
class Demoo {
        public int a = 10;        // public - accessible everywhere
        protected int b = 20;     // protected - accessible in subclass and same package
        int c = 30;               // default - same package only
        private int d = 40;       // private - only inside the same class

        public void show() {
            System.out.println("Public: " + a);
            System.out.println("Protected: " + b);
            System.out.println("Default: " + c);
            System.out.println("Private: " + d);
        }
    }

    public class AccessModifiers {
        public static void main(String[] args) {
            Demoo am = new Demoo();
            am.show();
        }

}
