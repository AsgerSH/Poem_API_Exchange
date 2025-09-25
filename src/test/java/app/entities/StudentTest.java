package app.entities;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

class StudentTest {

    @Test
    void getName() {
        Student student = new Student("Asger", 30, 5);
        assertThat(student.getName(), is("Asger"));

    }

    @Test
    void getAge() {
        Student student = new Student("Asger", 30, 5);
        assertThat(student.getAge(), equalTo(30));
        assertThat(student.getAge(), greaterThan(25));
    }

    @Test
    void getGpa() {
        Student student = new Student("Asger", 30, 5);
        assertThat(student.getGpa(), equalTo(5.0));
        assertThat(student.getGpa(), closeTo(5.0, 0.001));
        assertThat(student.getGpa(), greaterThan(3.0));
    }

    @Test
    void getFriends() {
        Student student = new Student("Asger", 30, 5);



    }

    @Test
    void addFriend() {
        Student student = new Student("Asger", 30, 5);
        Student friend = new Student("Bob", 35, 1);
        student.addFriend(friend);

        assertThat(student.getFriends(), contains(friend));
        assertThat(student.getFriends(), hasSize(1));
        assertThat(student.getFriends(), hasItem(hasProperty("name", equalTo("Bob"))));
    }
}