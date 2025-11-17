// this 3rd question ans:
    class Student {
        private String name;
        private int age;
        private int roll_no;

        // Getters
        public String getName() { return name; }
        public int getAge() { return age; }
        public int getRollNo() { return roll_no; }
        // Setters
        public void setName(String name) { this.name = name; }
        public void setAge(int age) { this.age = age; }
        public void setRollNo(int roll_no) { this.roll_no = roll_no; }
    }

    public class Encapsulation {
        public static void main(String[] args) {
            Student s = new Student();
            s.setName("Shiva");
            s.setAge(23);     // assign values
            s.setRollNo(342);

            System.out.println("Name: " + s.getName());
            System.out.println("Age: " + s.getAge());
            System.out.println("Roll No: " + s.getRollNo());
        }
    }

