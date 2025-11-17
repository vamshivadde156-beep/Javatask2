// this first question ans
    class Parent {
        String name = " Srinu";

        Parent() {
            System.out.println("Parent class constructor called");
        }

        void display() {
            System.out.println("Parent Display Method");
        }
    }

    class Son extends Parent {
        String name = "Ramesh";

        Son() {
            super(); // calling parent class constructor
            System.out.println("Son class constructor called");
        }

        void showDetails() {
            System.out.println("Child Name: " + name);
            System.out.println("Parent Name: " + super.name); // super keyword for variable
            super.display(); // calling parent method
        }
    }

    public class Details {
        public static void main(String[] args) {
            Son s = new Son();
            s.showDetails();
        }
    }

