package ru.stepup.students.model;

import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mockito;
import ru.stepup.students.service.CheckGrade;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

class StudentTest {

    private CheckGrade checkGrade;

    private Student stud;

    @BeforeEach
    void setUp() {
        stud = new Student("Anatoly");
        checkGrade = Mockito.mock(CheckGrade.class);
        stud.setCheckGrade(checkGrade);
    }

    @ParameterizedTest
    @MethodSource("ru.stepup.students.model.GradeSource#nextInvalidGrade")
    void testAddInvalidGrade(int x) {
        when(checkGrade.checkGrade(x)).thenReturn(false);
        assertThrows(IllegalArgumentException.class, () -> stud.addGrade(x));
    }

    @ParameterizedTest
    @MethodSource("ru.stepup.students.model.GradeSource#nextValidGrade")
    void testAddValidGrade(int x) {
        when(checkGrade.checkGrade(x)).thenReturn(true);
        assertDoesNotThrow(() -> stud.addGrade(x));
    }

    @Test
    void testGetGrades() {
        when(checkGrade.checkGrade(Mockito.anyInt())).thenReturn(true);
        stud.addGrade(4);
        stud.addGrade(4);
        stud.addGrade(5);
        List<Integer> grades = stud.getGrades();
        grades = List.of(3, 3, 2);
        Assertions.assertNotEquals(grades, stud.getGrades());
    }

    @Test
    void testEqualsStudent() {
        var stud2 = new Student("Alexander");
        Assertions.assertNotEquals(stud, stud2);
    }
}

class GradeSource {

    public static List<Integer> nextInvalidGrade() {
        return List.of(0, 1,  6, 7, 8, 9, 10);
    }

    public static List<Integer> nextValidGrade() {
        return List.of(2, 3, 4, 5);
    }
}