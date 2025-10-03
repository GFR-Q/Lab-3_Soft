package world.globalcargo.lab3;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data

public class Student {
    private Long id;
    private String name;
    private String surname;
    private int exam;
    private String mark;
    public Student() {
    }

    public Student(String name, String surname, int exam) {
        this.name = name;
        this.surname = surname;
        this.exam = exam;
    }
    public void checkMark(){
        if(this.exam >= 90){
            this.mark = "A";
        }
        else if(this.exam >= 75){
            this.mark = "B";
        }
        else if(this.exam >= 60){
            this.mark = "C";
        }
        else if(this.exam >= 50){
            this.mark = "D";
        }
        else{
            this.mark = "F";
        }
    }

}
