package com.line.member;

public abstract class Member {
    private final long id;
    private String name;
    private String type;
    private int borrowingLimit;
    private int noHeld;
    public Member(final long id, final String name,final String type,final int borrowingLimit){
        this.id = id;
        this.name = name;
        this.type= type;
        this.borrowingLimit = borrowingLimit;
        noHeld = 0;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public int getBorrowingLimit() {
        return borrowingLimit;
    }

    public int getNoHeld() {
        return noHeld;
    }

    public boolean canBorrow(){
        return noHeld <= borrowingLimit;
    }
    public void addBorrowed(){
        if(!canBorrow())
            return;
        noHeld++;
    }
    public void removeBorrowed(){
        if(noHeld <= 0)
            return;
        noHeld--;
    }
    public String getSummary() {
        return "Id: " + this.id + " -name: " + this.name
        + " -type: " + type + " -held count out of limit: " + noHeld + "/" + borrowingLimit
                + " get extra details: " + getExtraDetail();
    }
    public String getExtraDetail(){
        return "";
    }

    public abstract boolean validateExtraAttributes();
}
