package ru.stepup.students.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class StudentTest {

    private Student stud;

    @BeforeEach
    void setUp() {
        stud = new Student("Anatoly");
    }

    @ParameterizedTest
    @MethodSource("ru.stepup.students.model.GradeSource#nextInvalidGrade")
    void testAddInvalidGrade(int x) {
        assertThrows(IllegalArgumentException.class, () -> stud.addGrade(x));
    }

    @ParameterizedTest
    @MethodSource("ru.stepup.students.model.GradeSource#nextValidGrade")
    void testAddValidGrade(int x) {
        assertDoesNotThrow(() -> stud.addGrade(x));
    }

    @Test
    void testGetGrades() {
        stud.addGrade(4);
        stud.addGrade(4);
        stud.addGrade(5);
        List<Integer> grades = stud.getGrades();
        grades = List.of(3, 3, 2);
        Assertions.assertNotEquals(grades, stud.getGrades());
        Assertions.assertEquals("Student{name=Anatoly, marks=[4, 4, 5]}", stud.toString());
    }

    @Test
    void testEqualsStudent() {
        var stud2 = new Student("Alexander");
        Assertions.assertNotEquals(stud, stud2);
    }

    @Test
    void testHashCodeStudent() {
        var stud2 = new Student("Anatoly");
        Assertions.assertEquals(stud.hashCode(), stud2.hashCode());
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