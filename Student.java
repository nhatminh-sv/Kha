public class Student {

    private int id;
    private String name;
    private int age;


    public Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    //  main
    public static void main(String[] args) {

        // Tạo đối tượng
        Student sv1 = new Student(1, "Nguyen Van An", 20);
        Student sv2 = new Student(2, "Tran Thi Binh", 21);

        System.out.println("ID: " + sv1.id +
                ", Name: " + sv1.name +
                ", Age: " + sv1.age);

        System.out.println("ID: " + sv2.id +
                ", Name: " + sv2.name +
                ", Age: " + sv2.age);
    }
}