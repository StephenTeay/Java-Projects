package studentGradeManagement;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.List;

public class GradeManager {
    List<Student> students;
    private static final String file_path = "C:\\Users\\LENOVO\\Downloads\\a.txt";

    public GradeManager(){
        students = new ArrayList<>();
        createDirectory();
    }

    public void createDirectory(){
        File directory = new File(file_path);
        if(!directory.exists()){
            directory.mkdir();
        }
    }

    public void addStudent(Student student) throws FileNotFoundException{
        students.add(student);
        saveToFile();
    }
    public void displayStudents(){
        if(students.isEmpty()){
            System.out.println("No student has been entered yet");
        }
        else{
            System.out.println("=".repeat(70));
            System.out.println("STUDENT GRADE REPORT ");
            System.out.println("=".repeat(70));

            for(Student student : students){
                System.out.println(student);
            }
            System.out.println("=".repeat(70));
            System.out.println("Total Number of Student :"+ students.size());
        }
    }

    public Student findStudent(String id){
        for(Student student : students){
            if(student.getStudentId().equals(id)){
                return student;
            }
        }
        return null;
    }
    public int getStudentCount(){
        return students.size();
    }

    public void saveToFile() throws FileNotFoundException {
        try {
            Formatter writer = new Formatter(file_path);
            for (Student student : students) {
                writer.format("%s %s %f %b\n", student.getStudentId(), student.getCourse(), student.calculateAverage(), student.isQualified());
            }
            writer.close();
        }
        catch (Exception e){
            System.out.println("Couldn't save file, an error occurred: "+ e.getMessage());
        }
    }

}
