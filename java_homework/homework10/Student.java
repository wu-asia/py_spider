
import java.io.Serializable;
import java.time.LocalDate;

public class Student implements Serializable {

    // 序列化版本号
    private static final long serialVersionUID = 1L;

    // 学生属性
    private String name;
    private String gender;
    private LocalDate birthDate;

    // 构造方法
    public Student(String name, String gender, LocalDate birthDate) {
        this.name = name;
        this.gender = gender;
        this.birthDate = birthDate;
    }

    // Getter 方法
    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    // 重写 toString() 方法
    @Override
    public String toString() {
        return "姓名：" + name
                + "，性别：" + gender
                + "，出生日期：" + birthDate;
    }
}
