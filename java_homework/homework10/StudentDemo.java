
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class StudentDemo {

    public static void main(String[] args) {

        // 创建学生对象
        Student s1 = new Student(
                "张三", "男", LocalDate.of(2005, 6, 15));

        Student s2 = new Student(
                "李四", "女", LocalDate.of(2004, 9, 20));

        Student s3 = new Student(
                "王五", "男", LocalDate.of(2005, 3, 10));

        // 将学生对象放入集合
        ArrayList<Student> students = new ArrayList<>();

        students.add(s1);
        students.add(s2);
        students.add(s3);

        // 写入文件
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(
                             new FileOutputStream("students.dat"))) {

            oos.writeObject(students);

            System.out.println("学生对象写入文件成功！");

        } catch (IOException e) {
            e.printStackTrace();
        }

        // 从文件读取对象
        try (ObjectInputStream ois =
                     new ObjectInputStream(
                             new FileInputStream("students.dat"))) {

            ArrayList<Student> result =
                    (ArrayList<Student>) ois.readObject();

            System.out.println("\n读取学生信息：");

            for (Student student : result) {
                System.out.println(student);
            }

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
