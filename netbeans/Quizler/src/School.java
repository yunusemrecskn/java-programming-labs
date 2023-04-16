/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
public class School {

    String name;
    int foundationyear;
    Course[] lecture;

    public School(String name, int foundationyear) {
        this.name = name;
        this.foundationyear = foundationyear;
        lecture = new Course[5];
    }

    public void addCourse(Course c) {
        for (int i = 0; i < lecture.length; i++) {
            if (lecture[i] == null) {
                lecture[i] = c;
                return;
            }
        }
    }

    public void listCourses() {
        for (int i = 0; i < lecture.length; i++) {
            System.out.println(lecture[i]);
        }
    }

}

public class Course {

    String name;
    int quota;

    public Course(String name, int quota) {
        this.name = name;
        this.quota = quota;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQuota() {
        return quota;
    }

    public void setQuota(int quota) {
        this.quota = quota;
    }

    public String toString() {
        return name + " " + quota;
    }

    public void increaseQuota(int number) {
        quota += number;
    }

    public static void main(String[] args) {
        School s1 = new School("Fsm ", 2010);
        Course c1 = new Course("Calculus", 10);
        Course c2 = new Course("physics", 20);
        s1.addCourse(c1);
        s1.addCourse(c2);
        s1.listCourses();
        System.out.println("*****");
        c1.increaseQuota(5);
        s1.listCourses();
    }
}
