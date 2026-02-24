package ru.stepup.students.model;

import java.util.ArrayList;
import java.util.List;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import ru.stepup.students.service.CheckGrade;

@ToString
@EqualsAndHashCode
public class Student {

    @Getter
    @Setter
    private String name;
    private List<Integer> grades = new ArrayList<>();

    @Setter
    private CheckGrade checkGrade;

    public Student(String name) {
        this.name = name;
    }

    public List<Integer> getGrades() {
        return new ArrayList<>(grades);
    }

    public void addGrade(int grade) {
        boolean validGrade = checkGrade.checkGrade(grade);
        if (!validGrade) {
            throw new IllegalArgumentException(grade + " is wrong grade");
        }
        grades.add(grade);
    }

    public int raiting() {
        return checkGrade.raiting(
                grades.stream()
                        .mapToInt(x -> x)
                        .sum());
    }
}
