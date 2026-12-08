package com.line.member;

public class Teacher extends Member{
    private String department;
    public Teacher(final long id,final String name ,final String department){
        super(id,name,MemberTypes.TEACHER,5);
        this.department = department;
    }
    public String getDepartment(){
        return this.department;
    }
    @Override
    public String getExtraDetail(){

        return "Department: " + this.department;
    }
    @Override
    public boolean validateExtraAttributes(){
        if(department.isBlank()){
            System.out.println("department must be not blank");
            return false;
        }
        return true;
    }


}
