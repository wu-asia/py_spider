
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();

        // 1. 录入十个学生的数据
        System.out.println("请输入十个学生的信息：");

        for (int i = 0; i < 10; i++) {

            System.out.println("\n第 " + (i + 1) + " 个学生：");

            System.out.print("学号：");
            String id = sc.nextLine();

            System.out.print("姓名：");
            String name = sc.nextLine();

            System.out.print("数学成绩：");
            double math = Double.parseDouble(sc.nextLine());

            System.out.print("外语成绩：");
            double english = Double.parseDouble(sc.nextLine());

            System.out.print("Java成绩：");
            double java = Double.parseDouble(sc.nextLine());

            Student student = new Student(
                    id, name, math, english, java);

            students.add(student);
        }

        // 2. 将学生数据写入文件
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(
                             new FileOutputStream("students.dat"))) {

            oos.writeObject(students);

            System.out.println("\n学生数据写入文件成功！");

        } catch (IOException e) {
            e.printStackTrace();
        }

        // 3. 从文件读取学生数据
        ArrayList<Student> result = new ArrayList<>();

        try (ObjectInputStream ois =
                     new ObjectInputStream(
                             new FileInputStream("students.dat"))) {

            result = (ArrayList<Student>) ois.readObject();

            System.out.println("\n===== 学生成绩及平均分 =====");

            double mathSum = 0;

            for (Student student : result) {

                System.out.println(student);

                System.out.printf(
                        "三门课程平均分：%.2f%n",
                        student.getAverage());

                mathSum += student.getMath();
            }

            // 4. 计算全体学生数学平均分
            double mathAverage = mathSum / result.size();

            System.out.printf(
                    "\n全体学生数学平均分：%.2f%n",
                    mathAverage);

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }

        sc.close();
    }
}
