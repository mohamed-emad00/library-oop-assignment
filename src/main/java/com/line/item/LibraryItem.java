package com.line.item;

public abstract class LibraryItem {
    private final long id;
    private String title;
    private long currentBorrowerId;
    private double dailyLateFee;
    private String typeName;

    public LibraryItem(final long id ,final String title,final double dailyLateFee,final String typeName){
        this.id = id;
        this.title = title;
        this.dailyLateFee = dailyLateFee;
        this.typeName = typeName;
    }

    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public long getCurrentBorrowerId() {
        return currentBorrowerId;
    }

    public double getDailyLateFee() {
        return dailyLateFee;
    }

    public String getTypeName() {
        return typeName;
    }

    public boolean isAvailable(){
        return currentBorrowerId == 0;

    }

    public boolean borrowBy(final long memberId){
        if(currentBorrowerId > 0){
            return false;
        }
        this.currentBorrowerId = memberId;
        return true;
    }
    public boolean returnBy(final long memberId){
        if(this.currentBorrowerId == memberId && memberId != 0){
            this.currentBorrowerId = 0;
            return true;
        }
        return false;
    }
    public double calculateLateFee(final int daysLate){
        return daysLate * this.dailyLateFee;
    }
    public String getSummary(){

        String availability = this.currentBorrowerId == 0 ? "Available" : "borrower ID: " + this.currentBorrowerId;

        return "Id: " + this.id
                + "- type: "
                + this.typeName +
                "- title: "
                + this.title
                + "- availability: "
                + availability
                + "\nExtra details: "
                +getExtraDetail();
    }


    public abstract String getExtraDetail();

    public abstract boolean validateExtraAttribute();

}
