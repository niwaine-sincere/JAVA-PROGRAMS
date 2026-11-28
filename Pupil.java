class Student {
    public String name = "Sincere";
    public void study(){
        System.out.println("pupil is studying");
    }
}

public class Pupil{
    public static void main(String[] args) {
        Student std = new Student();
        System.out.println(std.name);
        std.study();
    }
}
