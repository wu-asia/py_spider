
import java.io.Serializable;

public class Student implements Serializable {

    private static final long serialVersionUID = 1L;

    // 学生基本信息
    private String id;
    private String name;

    // 各科成绩
    private double math;
    private double english;
    private double java;

    // 构造方法
    public Student(String id, String name,
                    double math, double english, double java) {
        this.id = id;
        this.name = name;
        this.math = math;
        this.english = english;
        this.java = java;
    }

    // 计算学生三门课程的平均分
    public double getAverage() {
        return (math + english + java) / 3.0;
    }

    // 获取数学成绩
    public double getMath() {
        return math;
    }

    // 显示学生信息
    @Override
    public String toString() {
        return "学号：" + id
                + "，姓名：" + name
                + "，数学：" + math
                + "，外语：" + english
                + "，Java：" + java;
    }
}
