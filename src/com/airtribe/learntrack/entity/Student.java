package learntrack.entity;

import learntrack.util.IdGenerator;

public class Student extends Person{

    private String batch;
    private boolean active;

    //parameterized constructor
    public Student(String firstName, String lastName, String email, String batch, boolean active) {
        super(IdGenerator.getNextStudentId(),firstName,lastName,email);
        this.batch = batch;
        this.active = active;
    }

    // constructor overloading - Student without email
    public Student(String firstName, String lastName, String batch,boolean active) {
        super(IdGenerator.getNextStudentId(),firstName,lastName,null);
        this.batch=batch;
        this.active=active;
    }

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String getDisplayName(){
        String name= super.getDisplayName();
        return "student name is: "+name;
    }

}
