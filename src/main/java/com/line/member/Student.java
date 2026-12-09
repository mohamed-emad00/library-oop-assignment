package com.line.member;

public class Student extends Member {
    private int grade;

    public Student(final long id,final String name, final int grade){
        super(id,name,MemberTypes.STUDENT,3);
        this.grade = grade;
    }

    public int getGrade(){
        return this.grade;
    }

    @Override
    public String getExtraDetail(){
        return "Grade: " + this.grade;
    }
    @Override
    public boolean validateExtraAttributes(){
        if(grade < 1 || grade > 12){
            System.out.println("Invalid grade\nmust be between 1 to 12");
            return false;
        }
        return true;
    }


}
